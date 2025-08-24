package codes.chriskeenan.home.client.app.shared.feature.member.detail

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import codes.chriskeenan.home.client.app.shared.util.featureViewModel

@Composable
internal fun MemberDetailRoute(
    viewModel: MemberDetailViewModel = featureViewModel<MemberDetailViewModel, MemberDetailViewModel.Factory> { factory ->
        factory.create()
    },
    modifier: Modifier = Modifier,
) {
    val state by viewModel.uiState.current.collectAsState()

    MemberDetailScreen(
        state = state,
        modifier = modifier
    )
}