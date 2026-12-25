package com.android.systemui.clipboardoverlay;

import android.view.ViewTreeObserver;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ClipboardOverlayView$$ExternalSyntheticLambda2 implements ViewTreeObserver.OnPreDrawListener {
    public /* synthetic */ ClipboardOverlayView f$0;

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ClipboardOverlayView clipboardOverlayView = this.f$0;
        if (clipboardOverlayView.mMaxLines == 0) {
            clipboardOverlayView.mMaxLines = Math.max((clipboardOverlayView.mTextPreview.getHeight() - (clipboardOverlayView.mTextPreview.getPaddingBottom() + clipboardOverlayView.mTextPreview.getPaddingTop())) / clipboardOverlayView.mTextPreview.getLineHeight(), 1);
        }
        clipboardOverlayView.mTextPreview.setMaxLines(clipboardOverlayView.mMaxLines);
        if (LogUtil.getNormalDebug()) {
            StringBuilder sb = new StringBuilder("finishInflate size = ");
            sb.append(clipboardOverlayView.mTextPreview.getTextSize());
            sb.append(" ,mMaxLines: ");
            ClipboardOverlayView$$ExternalSyntheticOutline0.m(clipboardOverlayView.mMaxLines, LogUtil.TAG_COMMON, "ClipboardView", sb);
        }
        return true;
    }
}
