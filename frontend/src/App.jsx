import { useState } from 'react'
import './App.css'

const DISCIPLINAS = ['Disciplina 1', 'Disciplina 2', 'Disciplina 3', 'Disciplina 4', 'Disciplina 5']

const criarAluno = () => ({
  nome: '',
  notas: ['', '', '', '', ''],
  frequenciaPercentual: '',
})

function Aplicacao() {
  const [alunos, setAlunos] = useState([criarAluno()])
  const [carregando, setCarregando] = useState(false)
  const [erro, setErro] = useState('')
  const [relatorio, setRelatorio] = useState(null)

  const atualizarCampoAluno = (indiceAluno, campo, valor) => {
    setAlunos((atuais) =>
      atuais.map((aluno, indice) =>
        indice === indiceAluno ? { ...aluno, [campo]: valor } : aluno
      )
    )
  }

  const atualizarNota = (indiceAluno, indiceNota, valor) => {
    setAlunos((atuais) =>
      atuais.map((aluno, indice) => {
        if (indice !== indiceAluno) {
          return aluno
        }

        const notasAtualizadas = [...aluno.notas]
        notasAtualizadas[indiceNota] = valor

        return { ...aluno, notas: notasAtualizadas }
      })
    )
  }

  const adicionarAluno = () => {
    setAlunos((atuais) => [...atuais, criarAluno()])
  }

  const removerAluno = (indiceAluno) => {
    setAlunos((atuais) => atuais.filter((_, indice) => indice !== indiceAluno))
  }

  const montarPayload = () => ({
    alunos: alunos.map((aluno) => ({
      nome: aluno.nome,
      notas: aluno.notas.map((nota) => Number(nota)),
      frequenciaPercentual: Number(aluno.frequenciaPercentual),
    })),
  })

  const enviarFormulario = async (evento) => {
    evento.preventDefault()
    setCarregando(true)
    setErro('')
    setRelatorio(null)

    try {
      const resposta = await fetch('/api/relatorios/alunos', {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
        },
        body: JSON.stringify(montarPayload()),
      })

      const conteudo = await resposta.json()

      if (!resposta.ok) {
        throw new Error(conteudo.erro || conteudo.error || 'Erro ao calcular o relatorio.')
      }

      setRelatorio(conteudo)
    } catch (erroRequisicao) {
      setErro(erroRequisicao.message)
    } finally {
      setCarregando(false)
    }
  }

  return (
    <main className="app-shell">
      <header className="hero">
        <p className="eyebrow">Desafio Professor Carlos</p>
        <h1>Notas, frequencia e analise da turma</h1>
        <p>
          Cadastre os alunos, informe as 5 notas e a frequencia em percentual.
          O sistema calcula automaticamente medias e lista de atencao.
        </p>
      </header>

      <section className="panel">
        <form onSubmit={enviarFormulario}>
          {alunos.map((aluno, indiceAluno) => (
            <article key={indiceAluno} className="student-card">
              <div className="student-header">
                <h2>Aluno {indiceAluno + 1}</h2>
                {alunos.length > 1 && (
                  <button
                    type="button"
                    className="remove-btn"
                    onClick={() => removerAluno(indiceAluno)}
                  >
                    Remover
                  </button>
                )}
              </div>

              <div className="grid">
                <label>
                  Nome
                  <input
                    type="text"
                    required
                    value={aluno.nome}
                    onChange={(evento) => atualizarCampoAluno(indiceAluno, 'nome', evento.target.value)}
                    placeholder="Ex: Maria"
                  />
                </label>

                <label>
                  Frequencia (%)
                  <input
                    type="number"
                    min="0"
                    max="100"
                    step="0.01"
                    required
                    value={aluno.frequenciaPercentual}
                    onChange={(evento) =>
                      atualizarCampoAluno(indiceAluno, 'frequenciaPercentual', evento.target.value)
                    }
                    placeholder="0 a 100"
                  />
                </label>
              </div>

              <div className="grid grades-grid">
                {DISCIPLINAS.map((disciplina, indiceNota) => (
                  <label key={disciplina}>
                    {disciplina}
                    <input
                      type="number"
                      min="0"
                      max="10"
                      step="0.01"
                      required
                      value={aluno.notas[indiceNota]}
                      onChange={(evento) => atualizarNota(indiceAluno, indiceNota, evento.target.value)}
                      placeholder="0 a 10"
                    />
                  </label>
                ))}
              </div>
            </article>
          ))}

          <div className="actions">
            <button type="button" className="secondary-btn" onClick={adicionarAluno}>
              + Adicionar aluno
            </button>
            <button type="submit" className="primary-btn" disabled={carregando}>
              {carregando ? 'Calculando...' : 'Gerar relatorio'}
            </button>
          </div>
        </form>

        {erro && <p className="error-box">{erro}</p>}
      </section>

      {relatorio && (
        <section className="panel report-panel">
          <h2>Resultado</h2>

          <div className="table-wrap">
            <table>
              <thead>
                <tr>
                  <th>Aluno</th>
                  <th>Media</th>
                  <th>Frequencia</th>
                </tr>
              </thead>
              <tbody>
                {relatorio.alunos.map((aluno) => (
                  <tr key={aluno.nome}>
                    <td>{aluno.nome}</td>
                    <td>{aluno.mediaNotas}</td>
                    <td>{aluno.frequenciaPercentual}%</td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>

          <div className="chips">
            <h3>Media por disciplina</h3>
            {relatorio.mediaTurmaPorDisciplina.map((valor, indice) => (
              <span key={DISCIPLINAS[indice]} className="chip">
                {DISCIPLINAS[indice]}: {valor}
              </span>
            ))}
          </div>

          <p className="class-average">Media geral da turma: {relatorio.mediaGeralTurma}</p>

          <div className="lists">
            <div>
              <h3>Acima da media da turma</h3>
              <ul>
                {relatorio.alunosAcimaMediaTurma.length === 0 ? (
                  <li>Nenhum aluno</li>
                ) : (
                  relatorio.alunosAcimaMediaTurma.map((nome) => <li key={nome}>{nome}</li>)
                )}
              </ul>
            </div>

            <div>
              <h3>Frequencia abaixo de 75%</h3>
              <ul>
                {relatorio.alunosAbaixoLimiteFrequencia.length === 0 ? (
                  <li>Nenhum aluno</li>
                ) : (
                  relatorio.alunosAbaixoLimiteFrequencia.map((nome) => <li key={nome}>{nome}</li>)
                )}
              </ul>
            </div>
          </div>
        </section>
      )}
    </main>
  )
}

export default Aplicacao
