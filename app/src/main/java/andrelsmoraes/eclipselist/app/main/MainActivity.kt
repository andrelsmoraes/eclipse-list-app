package andrelsmoraes.eclipselist.app.main

import andrelsmoraes.eclipselist.app.feature.eclipse.ui.list.EclipseListRoute
import andrelsmoraes.eclipselist.app.ui.theme.EclipseListAppTheme
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EclipseListAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    EclipseListRoute(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
