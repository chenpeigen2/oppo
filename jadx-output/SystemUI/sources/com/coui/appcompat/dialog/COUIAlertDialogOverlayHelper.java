package com.coui.appcompat.dialog;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.android.systemui.R;
import com.coui.appcompat.contextutil.COUIContextUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUIAlertDialogOverlayHelper {
    public final Context mContext;
    public ColorDrawable mDefaultSurfaceOverlay;
    public Drawable mFallbackOverlay;
    public Drawable mOverlay;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OverlayMode {
        public static final /* synthetic */ OverlayMode[] $VALUES;
        public static final OverlayMode BLUR_DEGRADED;
        public static final OverlayMode OVERLAY_ONLY;

        static {
            OverlayMode overlayMode = new OverlayMode("OVERLAY_ONLY", 0);
            OVERLAY_ONLY = overlayMode;
            OverlayMode overlayMode2 = new OverlayMode("BLUR_ACTIVE", 1);
            OverlayMode overlayMode3 = new OverlayMode("BLUR_DEGRADED", 2);
            BLUR_DEGRADED = overlayMode3;
            $VALUES = new OverlayMode[]{overlayMode, overlayMode2, overlayMode3};
        }

        public static OverlayMode valueOf(String str) {
            return (OverlayMode) Enum.valueOf(OverlayMode.class, str);
        }

        public static OverlayMode[] values() {
            return (OverlayMode[]) $VALUES.clone();
        }
    }

    public COUIAlertDialogOverlayHelper(Context context) {
        this.mContext = context;
    }

    private Drawable getDefaultSurfaceOverlay() {
        if (this.mDefaultSurfaceOverlay == null) {
            this.mDefaultSurfaceOverlay = new ColorDrawable(COUIContextUtil.getAttrColor(R.attr.couiColorSurface, 0, this.mContext));
        }
        return this.mDefaultSurfaceOverlay;
    }

    public final void applyOverlayState(View view, OverlayMode overlayMode) {
        if (view == null) {
            return;
        }
        int iOrdinal = overlayMode.ordinal();
        if (iOrdinal == 0) {
            Drawable defaultSurfaceOverlay = this.mOverlay;
            if (defaultSurfaceOverlay == null) {
                defaultSurfaceOverlay = getDefaultSurfaceOverlay();
            }
            view.setBackground(defaultSurfaceOverlay);
            view.setVisibility(0);
            return;
        }
        if (iOrdinal == 1) {
            view.setBackground(null);
            view.setVisibility(8);
        } else {
            if (iOrdinal != 2) {
                return;
            }
            Drawable defaultSurfaceOverlay2 = this.mOverlay;
            if (defaultSurfaceOverlay2 == null && (defaultSurfaceOverlay2 = this.mFallbackOverlay) == null) {
                defaultSurfaceOverlay2 = getDefaultSurfaceOverlay();
            }
            view.setBackground(defaultSurfaceOverlay2);
            view.setVisibility(0);
        }
    }

    public void setBlurFallbackOverlay(Drawable drawable) {
        Drawable drawableMutate;
        if (drawable == null) {
            drawableMutate = null;
        } else {
            drawableMutate = drawable.mutate();
            drawableMutate.setCallback(null);
        }
        this.mFallbackOverlay = drawableMutate;
        this.mDefaultSurfaceOverlay = null;
    }

    public void setDialogOverlay(Drawable drawable) {
        Drawable drawableMutate;
        if (drawable == null) {
            drawableMutate = null;
        } else {
            drawableMutate = drawable.mutate();
            drawableMutate.setCallback(null);
        }
        this.mOverlay = drawableMutate;
        this.mDefaultSurfaceOverlay = null;
    }

    public void setFallbackColor(int i) {
        this.mFallbackOverlay = new ColorDrawable(i);
        this.mDefaultSurfaceOverlay = null;
    }
}
