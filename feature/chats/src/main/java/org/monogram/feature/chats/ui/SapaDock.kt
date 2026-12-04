package org.monogram.feature.chats.ui

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.Folder
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.monogram.core.ui.components.pressScale

private val DockItemWidth = 88.dp
private val DockItemHeight = 52.dp

/**
 * Sapa dock: three destinations in one floating pill. The lime marker springs to the tapped
 * item, then returns to Chat once the other screen has taken over.
 */
@Composable
internal fun SapaDock(
    chatsLabel: String,
    foldersLabel: String,
    meLabel: String,
    onFolders: () -> Unit,
    onMe: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val scheme = MaterialTheme.colorScheme
    val scope = rememberCoroutineScope()
    var target by remember { mutableIntStateOf(0) }
    val markerX by animateDpAsState(
        targetValue = DockItemWidth * target,
        animationSpec = spring(dampingRatio = 0.7f, stiffness = 520f),
        label = "dockMarker",
    )
    val go: (Int, () -> Unit) -> Unit = { index, action ->
        target = index
        action()
        scope.launch {
            delay(450)
            target = 0
        }
    }
    Surface(
        modifier = modifier
            .navigationBarsPadding()
            .padding(bottom = 12.dp),
        shape = MaterialTheme.shapes.extraLarge,
        color = scheme.surfaceContainerHigh,
        shadowElevation = 8.dp,
        border = BorderStroke(1.dp, scheme.onSurface.copy(alpha = 0.08f)),
    ) {
        Box(modifier = Modifier.padding(6.dp)) {
            Box(
                modifier = Modifier
                    .offset(x = markerX)
                    .size(width = DockItemWidth, height = DockItemHeight)
                    .clip(MaterialTheme.shapes.large)
                    .background(scheme.secondaryContainer),
            )
            Row {
                DockItem(Icons.Outlined.ChatBubbleOutline, chatsLabel, target == 0) { go(0) {} }
                DockItem(Icons.Outlined.Folder, foldersLabel, target == 1) { go(1, onFolders) }
                DockItem(Icons.Outlined.Person, meLabel, target == 2) { go(2, onMe) }
            }
        }
    }
}

@Composable
private fun DockItem(
    icon: ImageVector,
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
) {
    val scheme = MaterialTheme.colorScheme
    val tint by animateColorAsState(
        targetValue = if (selected) scheme.onSecondaryContainer else scheme.onSurfaceVariant,
        label = "dockTint",
    )
    val source = remember { MutableInteractionSource() }
    Column(
        modifier = Modifier
            .width(DockItemWidth)
            .height(DockItemHeight)
            .pressScale(source, pressedScale = 0.92f)
            .clip(MaterialTheme.shapes.large)
            .clickable(interactionSource = source, indication = null, role = Role.Tab, onClick = onClick),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Icon(imageVector = icon, contentDescription = null, tint = tint, modifier = Modifier.size(22.dp))
        Text(text = label, style = MaterialTheme.typography.labelSmall, color = tint)
    }
}
