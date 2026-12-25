package com.coui.animatekit.progressive;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ProgressiveRegistration {
    public static final ProgressiveRegistration INSTANCE = new ProgressiveRegistration();
    private static final int[] screenLocTmp = new int[2];

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ScreenCenterEntry {
        public final float bottom;
        public final float centerX;
        public final float top;
        private final View view;

        public ScreenCenterEntry(View view, float f, float f2, float f3) {
            this.view = view;
            this.top = f;
            this.bottom = f2;
            this.centerX = f3;
        }

        public final float getBottom() {
            return this.bottom;
        }

        public final float getCenterX() {
            return this.centerX;
        }

        public final float getTop() {
            return this.top;
        }

        public final View getView() {
            return this.view;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int groupViewsByRowIndexFromScreenCenterY(java.util.Collection<? extends android.view.View> r29, java.util.Map<java.lang.Integer, java.util.List<android.view.View>> r30, java.util.Map<android.view.View, ? extends android.view.View> r31, java.lang.Float r32) {
        /*
            Method dump skipped, instructions count: 626
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.animatekit.progressive.ProgressiveRegistration.groupViewsByRowIndexFromScreenCenterY(java.util.Collection, java.util.Map, java.util.Map, java.lang.Float):int");
    }
}
