package core.widget.previews

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import core.theme.AppTheme
import core.widget.MovieAppBar

@Preview
@Composable
fun MovieAppBarWithoutBackIconPreview() {
    AppTheme {
        MovieAppBar(
            title = "Back",
        )
    }

}

@Preview
@Composable
fun MovieAppBarWithBackIconPreview() {
    AppTheme {
        MovieAppBar(
            title = "Back",
            onBackClick = {}
        )
    }
}
