package codes.chriskeenan.home.client.app.shared.feature.member.list

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import codes.chriskeenan.home.client.app.shared.util.featureViewModel

@Composable
internal fun MemberListRoute(
    viewModel: MemberListViewModel = featureViewModel<MemberListViewModel, MemberListViewModel.Factory> { factory ->
        factory.create()
    },
    modifier: Modifier = Modifier,
) {
    val state by viewModel.uiState.current.collectAsState()

    MemberListScreen(
        state = state,
        modifier = modifier
    )
}