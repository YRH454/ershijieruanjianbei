package com.wangzan101.mika.chat.ui

import android.content.Context
import android.text.format.DateUtils
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.wangzan101.mika.R
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId

/** 隔了一阵的两轮之间,居中一行浅色小字的时间(见 [timeMarkAt])。 */
@Composable
internal fun TimeMarkLine(ms: Long, key: String, previousMs: Long?) {
    val context = LocalContext.current
    val zone = ZoneId.systemDefault()
    val day = Instant.ofEpochMilli(ms).atZone(zone).toLocalDate()
    val today = LocalDate.now(zone)
    val label = when {
        previousMs != null && Instant.ofEpochMilli(previousMs).atZone(zone).toLocalDate() == day -> chatTime(context, ms)
        day == today -> context.getString(R.string.usage_today)
        day == today.minusDays(1) -> context.getString(R.string.drawer_yesterday)
        else -> DateUtils.formatDateTime(context, ms, DateUtils.FORMAT_SHOW_DATE or DateUtils.FORMAT_ABBREV_MONTH)
    }
    ThreadDivider(label, Modifier.padding(top = 12.dp, bottom = 8.dp).testTag(key))
}

/** 对话里的时刻:今天的只给时间,昨天的是「昨天 21:30」,更早的带上日期。 */
internal fun chatTime(context: Context, ms: Long): String =
    if (!DateUtils.isToday(ms) && DateUtils.isToday(ms + DateUtils.DAY_IN_MILLIS)) {
        context.getString(R.string.chat_time_yesterday, DateUtils.formatDateTime(context, ms, DateUtils.FORMAT_SHOW_TIME))
    } else {
        callTime(context, ms)
    }
