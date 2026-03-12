package com.example.linuxkaliapp

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.linuxkaliapp.databinding.ActivityMainBinding
import com.example.linuxkaliapp.ui.linux.LinuxCommandsFragment
import com.example.linuxkaliapp.ui.kali.KaliToolsFragment
import com.example.linuxkaliapp.ui.records.RecordsFragment

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        try {
            binding = ActivityMainBinding.inflate(layoutInflater)
            setContentView(binding.root)

            setSupportActionBar(binding.toolbar)

            // 默认显示Linux命令页面
            if (savedInstanceState == null) {
                loadFragment(LinuxCommandsFragment())
                binding.toolbar.title = getString(R.string.title_linux_commands)
            }

            // 底部导航点击事件
            binding.bottomNavigation.setOnItemSelectedListener { item ->
                when (item.itemId) {
                    R.id.navigation_linux -> {
                        loadFragment(LinuxCommandsFragment())
                        binding.toolbar.title = getString(R.string.title_linux_commands)
                        true
                    }
                    R.id.navigation_records -> {
                        loadFragment(RecordsFragment())
                        binding.toolbar.title = getString(R.string.title_user_records)
                        true
                    }
                    R.id.navigation_kali -> {
                        loadFragment(KaliToolsFragment())
                        binding.toolbar.title = getString(R.string.title_kali_tools)
                        true
                    }
                    else -> false
                }
            }
        } catch (e: Exception) {
            Log.e("MainActivity", "Error: ${e.message}", e)
        }
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
}
