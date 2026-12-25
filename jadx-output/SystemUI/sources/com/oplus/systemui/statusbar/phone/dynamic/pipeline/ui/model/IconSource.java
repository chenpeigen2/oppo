package com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.model;

import android.graphics.drawable.Drawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class IconSource {
    public final boolean iconTintable;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class DrawableIconSource extends IconSource {
        private final Drawable iconDrawable;

        public DrawableIconSource(Drawable drawable, boolean z) {
            super(z);
            this.iconDrawable = drawable;
        }

        public final Drawable getIconDrawable() {
            return this.iconDrawable;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ResourceIconSource extends IconSource {
        public final int iconResId;

        public ResourceIconSource(int i, boolean z) {
            super(z);
            this.iconResId = i;
        }

        public final int getIconResId() {
            return this.iconResId;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class StateLinkIconSource extends IconSource {
        public int iconState;

        public final int getIconState() {
            return this.iconState;
        }
    }

    public IconSource(boolean z) {
        this.iconTintable = z;
    }

    public final boolean getIconTintable() {
        return this.iconTintable;
    }
}
