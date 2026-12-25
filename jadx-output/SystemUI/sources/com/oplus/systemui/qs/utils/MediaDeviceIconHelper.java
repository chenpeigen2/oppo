package com.oplus.systemui.qs.utils;

import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaDeviceIconHelper {
    public static final MediaDeviceIconHelper INSTANCE = new MediaDeviceIconHelper();

    public static final int toNoThemeResId(int i) {
        return i == R.drawable.status_bar_qs_bt_cellphone_ic ? R.drawable.status_bar_qs_bt_cellphone_ic_no_theme : i == R.drawable.status_bar_qs_bt_headphones_a2dp_ic ? R.drawable.status_bar_qs_bt_headphones_a2dp_ic_no_theme : i == R.drawable.status_bar_qs_bt_hearing_aid_ic ? R.drawable.status_bar_qs_bt_hearing_aid_ic_no_theme : i == R.drawable.status_bar_qs_bt_watch_ic ? R.drawable.status_bar_qs_bt_watch_ic_no_theme : i == R.drawable.status_bar_qs_bt_computer_ic ? R.drawable.status_bar_qs_bt_computer_ic_no_theme : i == R.drawable.status_bar_qs_bt_device_switch ? R.drawable.status_bar_qs_bt_device_switch_no_theme : i == R.drawable.status_bar_qs_icon_music_wired ? R.drawable.status_bar_qs_icon_music_wired_no_theme : i;
    }
}
