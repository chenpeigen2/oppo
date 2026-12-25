package com.oplus.systemui.notification.aod.notification;

import android.content.res.ColorStateList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class TextAodColor extends AodColor {
    public int curr;
    public final int end;
    private final ColorStateList original;
    public final int originalColor;
    public final int start;
    public int state;
    public static final Companion Companion = new Companion();
    private static final int[] COLOR_EMPTY = new int[0];

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public TextAodColor(int i, int i2, ColorStateList colorStateList, int i3, int i4) {
        super(i);
        this.state = i;
        this.curr = i2;
        this.original = colorStateList;
        this.start = i3;
        this.end = i4;
        this.originalColor = colorStateList != null ? colorStateList.getColorForState(COLOR_EMPTY, 0) : 0;
    }

    public final int getCurr() {
        return this.curr;
    }

    public final int getEnd() {
        return this.end;
    }

    public final ColorStateList getOriginal() {
        return this.original;
    }

    public final int getOriginalColor() {
        return this.originalColor;
    }

    public final int getStart() {
        return this.start;
    }

    @Override // com.oplus.systemui.notification.aod.notification.AodColor
    public int getState() {
        return this.state;
    }

    public final void setCurr(int i) {
        this.curr = i;
    }

    @Override // com.oplus.systemui.notification.aod.notification.AodColor
    public void setState(int i) {
        this.state = i;
    }
}
