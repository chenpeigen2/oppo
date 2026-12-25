package com.oplus.systemui.scenario.host.impl.domain.binder;

import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.android.systemui.R;
import com.oplus.systemui.scenario.host.impl.ui.composable.LocalViewsMapKt;
import com.oplusos.systemui.common.viewdialog.model.DialogPage;
import com.oplusos.systemui.common.viewdialog.model.ViewDialogNavigation;
import com.oplusos.systemui.common.viewdialog.model.ViewDialogPage;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class ScenarioDialogViewBinder$$ExternalSyntheticLambda9 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ ScenarioDialogViewBinder$$ExternalSyntheticLambda9(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                Context context = (Context) obj;
                return ((ViewDialogPage) ((DialogPage) this.f$0)).onCreatePageView(context, (ViewDialogNavigation) this.f$1);
            case 1:
                ViewDialogPage viewDialogPage = (ViewDialogPage) ((DialogPage) this.f$0);
                viewDialogPage.updateConfiguration((View) obj, (Configuration) this.f$1);
                return Unit.INSTANCE;
            case 2:
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f$0;
                String str = (String) this.f$1;
                Context context2 = (Context) obj;
                ScenarioDialogViewBinder$$ExternalSyntheticLambda13 scenarioDialogViewBinder$$ExternalSyntheticLambda13 = new ScenarioDialogViewBinder$$ExternalSyntheticLambda13(2);
                scenarioDialogViewBinder$$ExternalSyntheticLambda13.f$0 = context2;
                VarHandle.storeStoreFence();
                return LocalViewsMapKt.getOrCreateView(concurrentHashMap, context2, str, scenarioDialogViewBinder$$ExternalSyntheticLambda13);
            default:
                String str2 = (String) this.f$0;
                Integer num = (Integer) this.f$1;
                View view = (View) obj;
                ImageView imageView = (ImageView) view.findViewById(R.id.scenario_icon);
                if (imageView != null) {
                    if (num != null) {
                        imageView.setImageResource(num.intValue());
                        imageView.setVisibility(0);
                    } else {
                        imageView.setVisibility(8);
                    }
                }
                TextView textView = (TextView) view.findViewById(R.id.text);
                if (textView != null) {
                    textView.setText(str2);
                }
                return Unit.INSTANCE;
        }
    }
}
