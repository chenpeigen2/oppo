package androidx.window.embedding;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.core.util.Consumer;
import androidx.window.RequiresWindowSdkExtension;
import androidx.window.embedding.SplitController;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface EmbeddingBackend {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static Function1 decorator = new EmbeddingBackend$Companion$$ExternalSyntheticLambda0();

        private Companion() {
        }

        public final EmbeddingBackend getInstance(Context context) {
            return (EmbeddingBackend) decorator.invoke(ExtensionEmbeddingBackend.Companion.getInstance(context));
        }

        public final void overrideDecorator(EmbeddingBackendDecorator embeddingBackendDecorator) {
            decorator = new EmbeddingBackend$Companion$overrideDecorator$1(1, embeddingBackendDecorator, EmbeddingBackendDecorator.class, "decorate", "decorate(Landroidx/window/embedding/EmbeddingBackend;)Landroidx/window/embedding/EmbeddingBackend;", 0);
        }
    }

    static EmbeddingBackend getInstance(Context context) {
        return Companion.getInstance(context);
    }

    static void overrideDecorator(EmbeddingBackendDecorator embeddingBackendDecorator) {
        Companion.overrideDecorator(embeddingBackendDecorator);
    }

    @RequiresWindowSdkExtension
    void addEmbeddedActivityWindowInfoCallbackForActivity(Activity activity, Consumer consumer);

    @RequiresWindowSdkExtension
    void addOverlayInfoCallback(String str, Executor executor, Consumer consumer);

    void addRule(EmbeddingRule embeddingRule);

    void addSplitListenerForActivity(Activity activity, Executor executor, Consumer consumer);

    @RequiresWindowSdkExtension
    void finishActivityStacks(Set<ActivityStack> set);

    ActivityStack getActivityStack(Activity activity);

    Set<EmbeddingRule> getRules();

    SplitController.SplitSupportStatus getSplitSupportStatus();

    boolean isActivityEmbedded(Activity activity);

    @RequiresWindowSdkExtension
    boolean pinTopActivityStack(int i, SplitPinRule splitPinRule);

    @RequiresWindowSdkExtension
    void removeEmbeddedActivityWindowInfoCallbackForActivity(Consumer consumer);

    @RequiresWindowSdkExtension
    void removeOverlayInfoCallback(Consumer consumer);

    void removeRule(EmbeddingRule embeddingRule);

    void removeSplitListenerForActivity(Consumer consumer);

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
