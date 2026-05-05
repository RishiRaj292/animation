package com.example.anim

import android.os.Bundle
import android.support.v7.app.AppCompatActivity
import android.view.animation.AnimationUtils
import android.widget.ImageView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val imageView=findViewById<ImageView>(R.id.imageView)
        val anim = AnimationUtils.loadAnimation(this, R.anim.fade_in)
//        val anim = AnimationUtils.loadAnimation(this, R.anim.fade_out)
//        val anim = AnimationUtils.loadAnimation(this, R.anim.zoomin)
//        val anim = AnimationUtils.loadAnimation(this, R.anim.rotate)
//        val anim = AnimationUtils.loadAnimation(this, R.anim.slide_up)
//        val anim = AnimationUtils.loadAnimation(this, R.anim.bounce)



        imageView.setOnClickListener() {
            imageView.startAnimation(anim)
        }
    }
}