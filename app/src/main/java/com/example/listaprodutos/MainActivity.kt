package com.example.listaprodutos

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.listaprodutos.Adapter.AdapterProduto
import com.example.listaprodutos.model.Produto

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val recyclerView_produtos = findViewById<RecyclerView>(R.id.recyclerView_produtos)
        recyclerView_produtos.layoutManager = LinearLayoutManager(this)
        recyclerView_produtos.setHasFixedSize(true)

        // configurar o Adapter
        val listaProdutos: MutableList<Produto> = mutableListOf()
        val adapterProduto = AdapterProduto(this, listaProdutos)
        recyclerView_produtos.adapter = adapterProduto

        val produto1 = Produto(
            R.drawable.ssd,
            "SSD SanDisk Plus 480GB",
            "Confiável, rápido e com muita capacidade. A SanDisk, pioneira em tecnologia de armazenamento de estado sólido.",
            "R$ 450,00"
        )
        listaProdutos.add(produto1)

        val produto2 = Produto(
            R.drawable.processador,
            "Processador Intel Core i5 10400F",
            "Desempenho poderoso para jogos e multitarefas. Ideal para quem busca eficiência e velocidade no dia a dia.",
            "R$ 899,00"
        )
        listaProdutos.add(produto2)

        val produto3 = Produto(
            R.drawable.placavd,
            "Placa de Vídeo RX 6600 12GB",
            "Gráficos incríveis e desempenho de sobra para jogos modernos e aplicações profissionais de alta demanda.",
            "R$ 1.600,00"
        )
        listaProdutos.add(produto3)

        val produto4 = Produto(
            R.drawable.teclado,
            "Teclado Mecânico Gamer Redragon Kumara",
            "Teclado compacto com switches mecânicos de alta durabilidade, iluminação RGB e resposta rápida para gamers exigentes.",
            "R$ 299,00"
        )
        listaProdutos.add(produto4)

        val produto5 = Produto(
            R.drawable.gabinete,
            "Gabinete Gamer Bluecase BG-015",
            "Design moderno com lateral em vidro temperado e excelente fluxo de ar, ideal para montar seu setup dos sonhos.",
            "R$ 379,00"
        )
        listaProdutos.add(produto5)

        val produto6 = Produto(
            R.drawable.memoria,
            "Memória RAM HyperX Fury 16GB DDR4",
            "Velocidade e estabilidade para qualquer aplicação. Melhore o desempenho do seu PC com a linha HyperX.",
            "R$ 469,00"
        )
        listaProdutos.add(produto6)

    }
}