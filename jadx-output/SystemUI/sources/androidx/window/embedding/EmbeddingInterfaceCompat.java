package androidx.window.embedding;

import android.app.Activity;
import android.os.Bundle;
import androidx.core.util.Consumer;
import androidx.window.RequiresWindowSdkExtension;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface EmbeddingInterfaceCompat {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface EmbeddingCallbackInterface {
        void onActivityStackChanged(List<ActivityStack> list);

        void onSplitInfoChanged(List<SplitInfo> list);
    }

    @RequiresWindowSdkExtension
    void addEmbeddedActivityWindowInfoCallbackForActivity(Activity activity, Consumer consumer);

    @RequiresWindowSdkExtension
    void addOverlayInfoCallback(String str, Executor executor, Consumer consumer);

    @RequiresWindowSdkExtension
    void finishActivityStacks(Set<ActivityStack> set);

    boolean isActivityEmbedded(Activity activity);

    @RequiresWindowSdkExtension
    boolean pinTopActivityStack(int i, SplitPinRule splitPinRule);

    @RequiresWindowSdkExtension
    void removeEmbeddedActivityWindowInfoCallbackForActivity(Consumer consumer);

    @RequiresWindowSdkExtension
    void removeOverlayInfoCallback(Consumer consumer);

    void setEmbeddingCallback(EmbeddingCallbackInterface embeddingCallbackInterface);

    @RequiresWindowSdkExtension
    void setEmbeddingConfiguration(EmbeddingConfiguration embeddingConfiguration);

    @RequiresWindowSdkExtension
    Bundle setLaunchingActivityStack(Bundle bundle, ActivityStack activityStack);

    @RequiresWindowSdkExtension
    void setOverlayAttributesCalculator(Function1 function1);

    @RequiresWindowSdkExtension
    Bundle setOverlayCreateParams(Bundle bundle, OverlayCreateParams overlayCreateParams);

    void setRules(Set<? extends EmbeddingRule> set);

    @RequiresWindowSdkExtension
    void setSplitAttributesCalculator(Function1 function1);

    @RequiresWindowSdkExtension
    void updateOverlayAttributes(String str, OverlayAttributes overlayAttributes);

    @RequiresWindowSdkExtension
    void updateSplitAttributes(SplitInfo splitInfo, SplitAttributes splitAttributes);
}
