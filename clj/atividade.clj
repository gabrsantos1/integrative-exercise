(ns sistema-notas.core)

(defn -main []
  (println "Quantos alunos na turma?")
  (let [num-alunos (Integer/parseInt (read-line))
        acumuladores (atom {:soma 0 :aprovados 0})]
    
    (dotimes [i num-alunos]
      (println (str "Nome do aluno " (inc i) ":"))
      (let [nome (read-line)]
        (println "Nota:")
        (let [nota (Double/parseDouble (read-line))
              conceito (cond
                         (>= nota 90) "A"
                         (>= nota 80) "B"
                         (>= nota 70) "C"
                         (>= nota 60) "D"
                         :else "F")]
          
          (swap! acumuladores update :soma + nota)
          (when (>= nota 60)
            (swap! acumuladores update :aprovados inc))
          
          (println (str nome " - Conceito: " conceito)))))

    (let [media (/ (:soma @acumuladores) num-alunos)
          desempenho (if (>= media 80)
                       "Turma excelente!"
                       (if (>= media 60)
                         "Bom desempenho!"
                         "E necessario melhorar!"))]
      (println (str "\n Media da turma: " media))
      (println (str "Aprovados: " (:aprovados @acumuladores)))
      (println (str "Desempenho geral: " desempenho)))))

(-main)
