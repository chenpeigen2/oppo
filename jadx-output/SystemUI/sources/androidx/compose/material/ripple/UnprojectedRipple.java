package androidx.compose.material.ripple;

import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.RippleDrawable;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import kotlin.ULong;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class UnprojectedRipple extends RippleDrawable {
    public boolean bounded;
    public boolean projected;
    private Color rippleColor;

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.Drawable
    public Rect getDirtyBounds() {
        if (!this.bounded) {
            this.projected = true;
        }
        Rect dirtyBounds = super.getDirtyBounds();
        this.projected = false;
        return dirtyBounds;
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final boolean isProjected() {
        return this.projected;
    }

    /* renamed from: setColor-DxMtmZc, reason: not valid java name */
    public final void m1039setColorDxMtmZc(float f, long j) {
        if (f > 1.0f) {
            f = 1.0f;
        }
        long jColor = ColorKt.Color(Color.m3002getRedimpl(j), Color.m3001getGreenimpl(j), Color.m2999getBlueimpl(j), f, Color.m3000getColorSpaceimpl(j));
        Color color = this.rippleColor;
        if (color == null ? false : ULong.m10838equalsimpl0(color.value, jColor)) {
            return;
        }
        this.rippleColor = Color.m2994boximpl(jColor);
        setColor(ColorStateList.valueOf(ColorKt.m3041toArgb8_81llA(jColor)));
    }
}
