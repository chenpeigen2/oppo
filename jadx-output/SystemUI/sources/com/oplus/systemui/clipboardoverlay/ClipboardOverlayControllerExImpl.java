package com.oplus.systemui.clipboardoverlay;

import android.app.PendingIntent;
import android.app.RemoteAction;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.provider.Settings;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.systemui.R;
import com.android.systemui.clipboardoverlay.ClipboardOverlayControllerEx;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.screenshot.OverlayActionChip;
import com.android.systemui.screenshot.OverlayActionChip$$ExternalSyntheticLambda0;
import com.coui.appcompat.tooltips.COUIToolTips;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ClipboardOverlayControllerExImpl extends ClipboardOverlayControllerEx {
    public static final Companion Companion = new Companion();
    private static final String FIRST_SHOW_CLIPBOARD_OVERLAY = "first_show_clipboard_overlay";
    private static final String OPLUS_SCREENSHOT_ACTION = "com.oplus.screenshot.intent.PREVIEW";
    private static final String PERMISSION = "oplus.permission.OPLUS_COMPONENT_SAFE";
    private static final String TAG = "ClipboardOverlayControllerExImpl";
    private final Context context;
    private COUIToolTips couiToolTips;
    public int isFirstShow;
    private Context viewContext;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public ClipboardOverlayControllerExImpl(Context context) {
        this.context = context;
        this.couiToolTips = new COUIToolTips(context);
        this.isFirstShow = Settings.Secure.getIntForUser(context.getContentResolver(), FIRST_SHOW_CLIPBOARD_OVERLAY, 1, -2);
    }

    @Override // com.android.systemui.clipboardoverlay.ClipboardOverlayControllerEx
    public OverlayActionChip createActionChip(LinearLayout linearLayout, RemoteAction remoteAction, Runnable runnable) throws Resources.NotFoundException {
        OverlayActionChip overlayActionChip = (OverlayActionChip) LayoutInflater.from(this.viewContext).inflate(R.layout.oplus_overlay_action_chip, (ViewGroup) linearLayout, false);
        overlayActionChip.setText(remoteAction.getTitle());
        overlayActionChip.setContentDescription(remoteAction.getTitle());
        PendingIntent actionIntent = remoteAction.getActionIntent();
        OverlayActionChip$$ExternalSyntheticLambda0 overlayActionChip$$ExternalSyntheticLambda0 = new OverlayActionChip$$ExternalSyntheticLambda0();
        overlayActionChip$$ExternalSyntheticLambda0.f$0 = actionIntent;
        overlayActionChip$$ExternalSyntheticLambda0.f$1 = runnable;
        VarHandle.storeStoreFence();
        overlayActionChip.setOnClickListener(overlayActionChip$$ExternalSyntheticLambda0);
        overlayActionChip.setAlpha(1.0f);
        return overlayActionChip;
    }

    @Override // com.android.systemui.clipboardoverlay.ClipboardOverlayControllerEx
    public final void dismissTooltip() {
        COUIToolTips cOUIToolTips;
        COUIToolTips cOUIToolTips2 = this.couiToolTips;
        if (cOUIToolTips2 == null || !cOUIToolTips2.isShowing() || (cOUIToolTips = this.couiToolTips) == null) {
            return;
        }
        cOUIToolTips.dismiss();
    }

    public final Context getContext() {
        return this.context;
    }

    @Override // com.android.systemui.clipboardoverlay.ClipboardOverlayControllerEx
    public Intent getEdiTextActivity(Context context) {
        return new Intent(context, (Class<?>) OplusEditTextActivity.class);
    }

    @Override // com.android.systemui.clipboardoverlay.ClipboardOverlayControllerEx
    public final int getImagePreviewSize() {
        return this.context.getResources().getDimensionPixelSize(R.dimen.overlay_x_scale);
    }

    @Override // com.android.systemui.clipboardoverlay.ClipboardOverlayControllerEx
    public final int getMarginsBottom() {
        return this.context.getResources().getDimensionPixelSize(R.dimen.overlay_ui_bottom);
    }

    @Override // com.android.systemui.clipboardoverlay.ClipboardOverlayControllerEx
    public final int getMaxFontSize() {
        return this.context.getResources().getDimensionPixelSize(R.dimen.clipboard_overlay_max_font);
    }

    @Override // com.android.systemui.clipboardoverlay.ClipboardOverlayControllerEx
    public String getPermission(String str) {
        return "oplus.permission.OPLUS_COMPONENT_SAFE";
    }

    @Override // com.android.systemui.clipboardoverlay.ClipboardOverlayControllerEx
    public String getScreenshotAction(String str) {
        return OPLUS_SCREENSHOT_ACTION;
    }

    @Override // com.android.systemui.clipboardoverlay.ClipboardOverlayControllerEx
    public String getShareExtraText(CharSequence charSequence) {
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    @Override // com.android.systemui.clipboardoverlay.ClipboardOverlayControllerEx
    public void initOverlayActionChips(Context context, View view, View view2) {
        this.viewContext = context;
        View viewFindViewById = view2.findViewById(R.id.overlay_action_chip_text);
        TextView textView = viewFindViewById instanceof TextView ? (TextView) viewFindViewById : null;
        if (textView != null) {
            textView.setText(context.getString(R.string.clipboard_send_devices));
        }
        View viewFindViewById2 = view.findViewById(R.id.overlay_action_chip_text);
        TextView textView2 = viewFindViewById2 instanceof TextView ? (TextView) viewFindViewById2 : null;
        if (textView2 != null) {
            textView2.setText(context.getString(R.string.clipboard_share));
        }
    }

    @Override // com.android.systemui.clipboardoverlay.ClipboardOverlayControllerEx
    public void logClipSource(String str) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("ClipboardSource:", str, "ClipboardOverlayControllerExImpl-->", "SystemUi--Common");
        }
    }

    @Override // com.android.systemui.clipboardoverlay.ClipboardOverlayControllerEx
    public void setClickableFalse(View view) {
        if (view.getVisibility() == 0) {
            view.setClickable(false);
        }
    }

    @Override // com.android.systemui.clipboardoverlay.ClipboardOverlayControllerEx
    public void showTooltip(View view) {
        COUIToolTips cOUIToolTips;
        if (this.isFirstShow != 1 || (cOUIToolTips = this.couiToolTips) == null || cOUIToolTips.isShowing()) {
            return;
        }
        COUIToolTips cOUIToolTips2 = this.couiToolTips;
        if (cOUIToolTips2 != null) {
            cOUIToolTips2.setDismissOnTouchOutside(false);
            cOUIToolTips2.setContent(this.context.getString(R.string.clipboard_overlay_window_edit_hint));
            cOUIToolTips2.showWithDirection(view, 64, true);
        }
        this.isFirstShow = 0;
        Settings.Secure.putIntForUser(this.context.getContentResolver(), FIRST_SHOW_CLIPBOARD_OVERLAY, 0, -2);
    }
}
