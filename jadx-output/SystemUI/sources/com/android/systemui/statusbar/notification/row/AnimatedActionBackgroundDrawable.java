package com.android.systemui.statusbar.notification.row;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.RippleDrawable;
import androidx.core.app.ActivityCompat;
import com.android.systemui.R;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AnimatedActionBackgroundDrawable extends RippleDrawable implements AnimatableActionBackground {
    /* JADX WARN: Illegal instructions before constructor call */
    public AnimatedActionBackgroundDrawable(Context context) {
        ColorStateList colorStateList = ActivityCompat.getColorStateList(R.color.notification_ripple_untinted_color, context);
        super(colorStateList == null ? ColorStateList.valueOf(0) : colorStateList, new BaseBackgroundDrawable(context), null);
    }

    @Override // com.android.systemui.statusbar.notification.row.AnimatableActionBackground
    public void animate(Function0 function0, Function0 function02, Function0 function03) {
        Object drawable = getDrawable(0);
        AnimatableActionBackground animatableActionBackground = drawable instanceof AnimatableActionBackground ? (AnimatableActionBackground) drawable : null;
        if (animatableActionBackground != null) {
            animatableActionBackground.animate(function0, function02, function03);
        }
    }
}
