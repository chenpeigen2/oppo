package com.android.systemui.statusbar.window;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.android.systemui.R;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class StatusBarWindowViewInflaterImpl implements StatusBarWindowViewInflater {
    @Override // com.android.systemui.statusbar.window.StatusBarWindowViewInflater
    public StatusBarWindowView inflate(Context context) {
        StatusBarWindowView statusBarWindowView = (StatusBarWindowView) LayoutInflater.from(context).inflate(R.layout.super_status_bar, (ViewGroup) null);
        if (statusBarWindowView != null) {
            return statusBarWindowView;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("R.layout.super_status_bar could not be properly inflated");
        return null;
    }
}
