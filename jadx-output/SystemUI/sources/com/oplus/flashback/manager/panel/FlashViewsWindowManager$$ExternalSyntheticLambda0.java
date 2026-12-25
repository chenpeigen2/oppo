package com.oplus.flashback.manager.panel;

import android.content.res.Configuration;
import com.oplus.flashback.model.data.FlashViewsImpl;
import com.oplus.flashback.model.data.ViewState;
import java.util.ArrayList;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class FlashViewsWindowManager$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ FlashViewsWindowManager$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                Configuration configuration = (Configuration) obj2;
                ViewState viewState = ((FlashViewsImpl) obj).getViewState();
                if (!viewState.isDestroyed()) {
                    viewState.view.dispatchConfigurationChanged(configuration);
                    break;
                }
                break;
            default:
                ((ArrayList) obj2).remove((ViewState) obj);
                break;
        }
    }
}
