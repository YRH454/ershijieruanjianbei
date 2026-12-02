package com.wangzan101.mika.chat.ui

import android.text.format.DateUtils
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.compositeOver
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.wangzan101.mika.R
import com.wangzan101.mika.ui.components.MikaLogo
import com.wangzan101.mika.ui.theme.DarkColors
import com.wangzan101.mika.ui.theme.LightColors
import com.wangzan101.mika.ui.theme.MikaColors
import com.wangzan101.mika.ui.theme.MikaIcons
import com.wangzan101.mika.ui.theme.MikaTheme
import com.wangzan101.mika.ui.theme.MikaType

// The Jetchat reference uses a common leading edge for both speakers.
// Keep these colors local to the conversation and honor custom Mika accents.
internal val MikaColors.threadAccent: Color
    get() = when (accent) {
        LightColors.accent -> Color(0xFF2945E8)
        DarkColors.accent -> Color(0xFFB6C3FF)
        else -> accent
    }

internal val MikaColors.threadOnAccent: Color
    get() = if (threadAccent.luminance() < 0.179f) Color.White else Color.Black

internal val MikaColors.threadBar: Color
    get() = threadAccent.copy(alpha = if (isDark) 0.11f else 0.085f).compositeOver(bg)

internal val MikaColors.threadAnswer: Color
    get() = if (isDark) Color(0xFF292B35) else Color(0xFFE4E4EE)

internal val ThreadBubble = RoundedCornerShape(topStart = 4.dp, topEnd = 20.dp, bottomEnd = 20.dp, bottomStart = 20.dp)

/** A group carries its speaker once. Continuations keep the same gutter without repeating the avatar. */
@Composable
internal fun ThreadMessage(
    fromUser: Boolean,
    modifier: Modifier = Modifier,
    continued: Boolean = false,
    atMs: Long? = null,
    content: @Composable () -> Unit,
) {
    val c = MikaTheme.colors
    val avatar = 36.dp
    Row(modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        if (continued) Spacer(Modifier.width(avatar)) else {
            val ring = if (fromUser) c.threadAccent else lerp(c.ink2, c.threadAccent, 0.25f)
            Box(
                Modifier.size(avatar).border(1.5.dp, ring, CircleShape).padding(3.dp)
                    .background(c.threadBar, CircleShape),
                contentAlignment = Alignment.Center,
            ) {
                if (fromUser) Icon(MikaIcons.Person, null, Modifier.size(18.dp), tint = c.ink)
                else MikaLogo(30.dp, corner = 15.dp)
            }
        }
        Column(Modifier.weight(1f)) {
            if (!continued) {
                Row(Modifier.padding(bottom = 4.dp), horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically) {
                    Text(if (fromUser) stringResource(R.string.chat_author_self) else ChatCopy.APP_TITLE,
                        style = MikaType.BodyStrong, color = c.ink)
                    if (atMs != null && atMs > 0L) {
                        Text(DateUtils.formatDateTime(LocalContext.current, atMs, DateUtils.FORMAT_SHOW_TIME),
                            style = ClockText, color = c.ink2)
                    }
                }
            }
            content()
        }
    }
}

@Composable
internal fun ThreadDivider(label: String, modifier: Modifier = Modifier) {
    val c = MikaTheme.colors
    Row(modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        HorizontalDivider(Modifier.weight(1f), color = c.hair)
        Text(label, style = MikaType.Label, color = c.ink2)
        HorizontalDivider(Modifier.weight(1f), color = c.hair)
    }
}
