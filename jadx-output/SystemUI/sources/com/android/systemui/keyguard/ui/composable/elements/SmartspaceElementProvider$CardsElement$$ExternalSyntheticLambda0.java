package com.android.systemui.keyguard.ui.composable.elements;

import android.view.View;
import android.widget.LinearLayout;
import com.android.systemui.keyguard.ui.composable.elements.SmartspaceElementProvider;
import com.android.systemui.plugins.keyguard.ui.composable.elements.MovableLockscreenElement;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SmartspaceElementProvider$CardsElement$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SmartspaceElementProvider f$0;
    public /* synthetic */ MovableLockscreenElement f$1;

    public /* synthetic */ SmartspaceElementProvider$CardsElement$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                View viewBuildAndConnectView = this.f$0.smartspaceController.buildAndConnectView(((SmartspaceElementProvider.CardsElement) this.f$1).getContext());
                viewBuildAndConnectView.getClass();
                return viewBuildAndConnectView;
            case 1:
                SmartspaceElementProvider smartspaceElementProvider = this.f$0;
                SmartspaceElementProvider.DWAColumnElement dWAColumnElement = (SmartspaceElementProvider.DWAColumnElement) this.f$1;
                final int i = 1;
                return SmartspaceElementProvider.access$setupDate(smartspaceElementProvider, dWAColumnElement.getContext(), dWAColumnElement.isLargeClock, new Function1() { // from class: com.android.systemui.keyguard.ui.composable.elements.SmartspaceElementProvider$DWARowElement$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        LinearLayout linearLayout = (LinearLayout) obj;
                        switch (i) {
                            case 0:
                                linearLayout.setOrientation(0);
                                break;
                            default:
                                linearLayout.setOrientation(1);
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                });
            default:
                SmartspaceElementProvider smartspaceElementProvider2 = this.f$0;
                SmartspaceElementProvider.DWARowElement dWARowElement = (SmartspaceElementProvider.DWARowElement) this.f$1;
                final int i2 = 0;
                return SmartspaceElementProvider.access$setupDate(smartspaceElementProvider2, dWARowElement.getContext(), dWARowElement.isLargeClock, new Function1() { // from class: com.android.systemui.keyguard.ui.composable.elements.SmartspaceElementProvider$DWARowElement$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        LinearLayout linearLayout = (LinearLayout) obj;
                        switch (i2) {
                            case 0:
                                linearLayout.setOrientation(0);
                                break;
                            default:
                                linearLayout.setOrientation(1);
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                });
        }
    }
}
