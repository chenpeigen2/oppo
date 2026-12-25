package com.oplus.systemui.notification.interruption.fullscreenbanner;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import com.android.systemui.R;
import com.oplus.systemui.notification.row.material.MaterialColorMode;
import com.oplus.systemui.notification.row.material.NotificationColorPalette;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class FullScreenBannerColorController$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ FullScreenBannerColorController f$0;
    public /* synthetic */ NotificationColorPalette f$1;
    public /* synthetic */ MaterialColorMode f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        NotificationColorPalette notificationColorPalette = this.f$1;
        MaterialColorMode materialColorMode = this.f$2;
        View view = (View) obj;
        if (view instanceof Button) {
            Button button = (Button) view;
            button.setTextColor(notificationColorPalette.getPrimaryLabelColor());
            Drawable background = button.getBackground();
            Drawable drawableMutate = background != null ? background.mutate() : null;
            GradientDrawable gradientDrawable = drawableMutate instanceof GradientDrawable ? (GradientDrawable) drawableMutate : null;
            if (gradientDrawable != null) {
                gradientDrawable.setColor(notificationColorPalette.getButtonBackgroundColor());
            }
        } else if (view instanceof EditText) {
            EditText editText = (EditText) view;
            editText.setTextColor(notificationColorPalette.getPrimaryLabelColor());
            editText.setHintTextColor(notificationColorPalette.getSecondaryColor());
            editText.setBackgroundTintMode(PorterDuff.Mode.SRC);
            editText.setBackgroundTintList(ColorStateList.valueOf(notificationColorPalette.getButtonBackgroundColor()));
        } else if (view instanceof ImageButton) {
            ImageButton imageButton = (ImageButton) view;
            if (imageButton.getId() != R.id.send_button) {
                imageButton.setImageTintList(ColorStateList.valueOf(notificationColorPalette.getPrimaryLabelColor()));
            }
        } else if (view instanceof TextView) {
            TextView textView = (TextView) view;
            textView.setTextColor((textView.getId() == R.id.app_name || materialColorMode == MaterialColorMode.MATERIAL) ? notificationColorPalette.getPrimaryLabelColor() : notificationColorPalette.getSecondaryColorLabel());
        }
        return Unit.INSTANCE;
    }
}
