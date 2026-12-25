package com.android.systemui.statusbar.pipeline.mobile.ui.binder;

import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Space;
import com.android.systemui.statusbar.pipeline.mobile.ui.VerboseMobileViewLogger;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.LocationBasedMobileViewModelKairos;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MobileIconBinderKairos$$ExternalSyntheticLambda12 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                ImageView imageView = (ImageView) this.f$0;
                Space space = (Space) this.f$1;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                imageView.setVisibility(zBooleanValue ? 0 : 8);
                space.setVisibility(zBooleanValue ? 0 : 8);
                break;
            default:
                LocationBasedMobileViewModelKairos locationBasedMobileViewModelKairos = (LocationBasedMobileViewModelKairos) this.f$0;
                ViewGroup viewGroup = (ViewGroup) this.f$1;
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                VerboseMobileViewLogger verboseLogger = locationBasedMobileViewModelKairos.getVerboseLogger();
                if (verboseLogger != null) {
                    verboseLogger.logBinderReceivedVisibility(viewGroup, locationBasedMobileViewModelKairos.getSubscriptionId(), zBooleanValue2);
                }
                viewGroup.setVisibility(zBooleanValue2 ? 0 : 8);
                viewGroup.requestLayout();
                break;
        }
        return Unit.INSTANCE;
    }
}
