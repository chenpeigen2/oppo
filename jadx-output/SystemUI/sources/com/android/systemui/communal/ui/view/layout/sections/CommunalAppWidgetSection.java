package com.android.systemui.communal.ui.view.layout.sections;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.android.systemui.R;
import com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel;
import com.android.systemui.communal.widgets.CommunalAppWidgetHostView;
import com.android.systemui.communal.widgets.WidgetInteractionHandler;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CommunalAppWidgetSection {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String TAG = "CommunalAppWidgetSection";
    private static final Lazy poolSize$delegate;
    private static final Lazy widgetExecutor$delegate;
    private final WidgetInteractionHandler interactionHandler;
    private final Executor uiBgExecutor;
    private final CommunalAppWidgetViewModel.Factory viewModelFactory;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final int getLISTENER_TAG() {
            String str = CommunalAppWidgetSection.TAG;
            return R.id.communal_widget_listener_tag;
        }

        public final int getPoolSize() {
            return ((Number) CommunalAppWidgetSection.poolSize$delegate.getValue()).intValue();
        }

        public final ThreadPoolExecutor getWidgetExecutor() {
            return (ThreadPoolExecutor) CommunalAppWidgetSection.widgetExecutor$delegate.getValue();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class WidgetAccessibilityDelegate extends View.AccessibilityDelegate {
        private final Function0 longClickAction;
        private final String longClickLabel;

        public WidgetAccessibilityDelegate(String str, Function0 function0) {
            this.longClickLabel = str;
            this.longClickAction = function0;
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_LONG_CLICK.getId(), this.longClickLabel.toLowerCase(Locale.ROOT)));
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            if (i != AccessibilityNodeInfo.AccessibilityAction.ACTION_LONG_CLICK.getId()) {
                return super.performAccessibilityAction(view, i, bundle);
            }
            this.longClickAction.invoke();
            return true;
        }
    }

    public static ThreadPoolExecutor $r8$lambda$3qs_8lKWfUt48BmRdpPiiuWc6mM() {
        Companion companion = Companion;
        return new ThreadPoolExecutor(companion.getPoolSize(), companion.getPoolSize(), 1L, TimeUnit.SECONDS, new LinkedBlockingQueue());
    }

    public static CommunalAppWidgetHostView $r8$lambda$ULdphbPJY5AWpl9VvfngmMyZbhc(CommunalAppWidgetSection communalAppWidgetSection, Context context) {
        CommunalAppWidgetHostView communalAppWidgetHostView = new CommunalAppWidgetHostView(context, communalAppWidgetSection.interactionHandler);
        communalAppWidgetHostView.setExecutor(Companion.getWidgetExecutor());
        return communalAppWidgetHostView;
    }

    static {
        final int i = 0;
        poolSize$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.communal.ui.view.layout.sections.CommunalAppWidgetSection$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        String str = CommunalAppWidgetSection.TAG;
                        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
                        if (iAvailableProcessors < 2) {
                            iAvailableProcessors = 2;
                        }
                        return Integer.valueOf(iAvailableProcessors);
                    default:
                        return CommunalAppWidgetSection.$r8$lambda$3qs_8lKWfUt48BmRdpPiiuWc6mM();
                }
            }
        });
        final int i2 = 1;
        widgetExecutor$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.communal.ui.view.layout.sections.CommunalAppWidgetSection$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        String str = CommunalAppWidgetSection.TAG;
                        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
                        if (iAvailableProcessors < 2) {
                            iAvailableProcessors = 2;
                        }
                        return Integer.valueOf(iAvailableProcessors);
                    default:
                        return CommunalAppWidgetSection.$r8$lambda$3qs_8lKWfUt48BmRdpPiiuWc6mM();
                }
            }
        });
    }

    public CommunalAppWidgetSection(Executor executor, WidgetInteractionHandler widgetInteractionHandler, CommunalAppWidgetViewModel.Factory factory) {
        this.uiBgExecutor = executor;
        this.interactionHandler = widgetInteractionHandler;
        this.viewModelFactory = factory;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0160  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Widget(boolean r22, kotlin.jvm.functions.Function0 r23, com.android.systemui.communal.domain.model.CommunalContentModel.WidgetContent.Widget r24, android.util.SizeF r25, boolean r26, androidx.compose.ui.Modifier r27, androidx.compose.runtime.Composer r28, int r29, int r30) {
        /*
            Method dump skipped, instructions count: 567
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.view.layout.sections.CommunalAppWidgetSection.Widget(boolean, kotlin.jvm.functions.Function0, com.android.systemui.communal.domain.model.CommunalContentModel$WidgetContent$Widget, android.util.SizeF, boolean, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }
}
