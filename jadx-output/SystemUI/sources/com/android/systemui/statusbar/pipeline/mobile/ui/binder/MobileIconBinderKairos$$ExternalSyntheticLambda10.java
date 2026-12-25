package com.android.systemui.statusbar.pipeline.mobile.ui.binder;

import android.content.res.ColorStateList;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.android.systemui.statusbar.StatusBarIconView;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MobileIconBinderKairos$$ExternalSyntheticLambda10 implements Function2 {
    public /* synthetic */ ImageView f$0;
    public /* synthetic */ FrameLayout f$1;
    public /* synthetic */ ImageView f$2;
    public /* synthetic */ ImageView f$3;
    public /* synthetic */ ImageView f$4;
    public /* synthetic */ ImageView f$5;
    public /* synthetic */ StatusBarIconView f$6;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ImageView imageView = this.f$0;
        FrameLayout frameLayout = this.f$1;
        ImageView imageView2 = this.f$2;
        ImageView imageView3 = this.f$3;
        ImageView imageView4 = this.f$4;
        ImageView imageView5 = this.f$5;
        StatusBarIconView statusBarIconView = this.f$6;
        Pair pair = (Pair) obj2;
        boolean zBooleanValue = ((Boolean) pair.component1()).booleanValue();
        MobileIconColors mobileIconColors = (MobileIconColors) pair.component2();
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(mobileIconColors.getTint());
        ColorStateList colorStateListValueOf2 = ColorStateList.valueOf(mobileIconColors.getContrast());
        imageView.setImageTintList(colorStateListValueOf);
        if (zBooleanValue) {
            frameLayout.setBackgroundTintList(colorStateListValueOf);
            imageView2.setImageTintList(colorStateListValueOf2);
        } else {
            imageView2.setImageTintList(colorStateListValueOf);
        }
        imageView3.setImageTintList(colorStateListValueOf);
        imageView4.setImageTintList(colorStateListValueOf);
        imageView5.setImageTintList(colorStateListValueOf);
        statusBarIconView.setDecorColor(mobileIconColors.getTint());
        return Unit.INSTANCE;
    }
}
