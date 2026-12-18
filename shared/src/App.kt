import androidx.compose.runtime.Composable
import core.AppContainer
import core.theme.AppTheme
import navigation.AppNavigation
import org.jetbrains.compose.reload.DevelopmentEntryPoint

@Composable
@DevelopmentEntryPoint
fun App(
    appContainer: AppContainer,
) {
    AppTheme {
        AppNavigation(appContainer = appContainer)
    }
}
