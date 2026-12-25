package com.android.systemui.statusbar.pipeline.mobile.ui.binder;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinderKairos;
import com.android.systemui.statusbar.pipeline.mobile.ui.model.MobileContentDescription;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MobileIconBinderKairos$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ MobileIconBinderKairos$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        Object obj3 = this.f$0;
        switch (i) {
            case 0:
                ((MobileIconBinderKairos.ModernStatusBarViewBindingKairosImpl) obj3).shouldIconBeVisible = ((Boolean) obj2).booleanValue();
                break;
            case 1:
                ((View) obj3).setVisibility(((Boolean) obj2).booleanValue() ? 0 : 8);
                break;
            case 2:
                ((StatusBarIconView) obj3).setDecorColor(((Integer) obj2).intValue());
                break;
            case 3:
                MobileContentDescriptionViewBinder.INSTANCE.bind((MobileContentDescription) obj2, (ViewGroup) obj3);
                break;
            default:
                Icon.Resource resource = (Icon.Resource) obj2;
                ((FrameLayout) obj3).setBackgroundResource(resource != null ? resource.getResId().intValue() : 0);
                break;
        }
        return Unit.INSTANCE;
    }
}
