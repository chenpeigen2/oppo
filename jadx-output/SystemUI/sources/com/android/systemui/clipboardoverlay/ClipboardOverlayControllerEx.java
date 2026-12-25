package com.android.systemui.clipboardoverlay;

import android.app.RemoteAction;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.LinearLayout;
import com.android.systemui.screenshot.OverlayActionChip;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class ClipboardOverlayControllerEx {
    public OverlayActionChip createActionChip(LinearLayout linearLayout, RemoteAction remoteAction, Runnable runnable) {
        return null;
    }

    public abstract void dismissTooltip();

    public Intent getEdiTextActivity(Context context) {
        return new Intent(context, (Class<?>) EditTextActivity.class);
    }

    public abstract int getImagePreviewSize();

    public abstract int getMarginsBottom();

    public abstract int getMaxFontSize();

    public String getPermission(String str) {
        return str;
    }

    public String getScreenshotAction(String str) {
        return str;
    }

    public CharSequence getShareExtraText(CharSequence charSequence) {
        return charSequence;
    }

    public void initOverlayActionChips(Context context, View view, View view2) {
    }

    public void logClipSource(String str) {
    }

    public void setClickableFalse(View view) {
    }

    public void showTooltip(View view) {
    }
}
