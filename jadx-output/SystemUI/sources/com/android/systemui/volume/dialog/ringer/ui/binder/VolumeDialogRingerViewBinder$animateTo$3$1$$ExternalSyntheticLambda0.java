package com.android.systemui.volume.dialog.ringer.ui.binder;

import android.animation.ArgbEvaluator;
import android.content.res.ColorStateList;
import android.widget.ImageButton;
import com.android.systemui.volume.dialog.ringer.ui.viewmodel.RingerButtonUiModel;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class VolumeDialogRingerViewBinder$animateTo$3$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ VolumeDialogRingerViewBinder f$0;
    public /* synthetic */ ImageButton f$1;
    public /* synthetic */ RingerButtonUiModel f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int[] colors;
        int[] colors2;
        VolumeDialogRingerViewBinder volumeDialogRingerViewBinder = this.f$0;
        ImageButton imageButton = this.f$1;
        RingerButtonUiModel ringerButtonUiModel = this.f$2;
        float fFloatValue = ((Float) obj).floatValue();
        ArgbEvaluator argbEvaluator = volumeDialogRingerViewBinder.rgbEvaluator;
        float fCoerceIn = RangesKt___RangesKt.coerceIn(fFloatValue, 0.0f, 1.0f);
        ColorStateList imageTintList = imageButton.getImageTintList();
        Integer numValueOf = null;
        int iIntValue = ((Integer) argbEvaluator.evaluate(fCoerceIn, (imageTintList == null || (colors2 = imageTintList.getColors()) == null) ? null : Integer.valueOf(ArraysKt___ArraysKt.first(colors2)), Integer.valueOf(ringerButtonUiModel.getTintColor()))).intValue();
        ArgbEvaluator argbEvaluator2 = volumeDialogRingerViewBinder.rgbEvaluator;
        float fCoerceIn2 = RangesKt___RangesKt.coerceIn(fFloatValue, 0.0f, 1.0f);
        ColorStateList color = VolumeDialogRingerViewBinderKt.access$backgroundShape(imageButton).getColor();
        if (color != null && (colors = color.getColors()) != null) {
            numValueOf = Integer.valueOf(colors[0]);
        }
        VolumeDialogRingerViewBinderKt.access$backgroundShape(imageButton).setColor(((Integer) argbEvaluator2.evaluate(fCoerceIn2, numValueOf, Integer.valueOf(ringerButtonUiModel.getBackgroundColor()))).intValue());
        imageButton.getBackground().invalidateSelf();
        imageButton.setColorFilter(iIntValue);
        return Unit.INSTANCE;
    }
}
