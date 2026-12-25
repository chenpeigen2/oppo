package com.android.systemui.qs.panels.ui.viewmodel;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.qs.panels.domain.interactor.TextFeedbackInteractor;
import com.android.systemui.qs.panels.domain.model.TextFeedbackModel;
import com.android.systemui.qs.panels.ui.viewmodel.TextFeedbackViewModel;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TextFeedbackContentViewModel extends HydratedActivatable {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public static final Companion Companion;
    private final Context context;
    private final TextFeedbackInteractor interactor;
    private final CoroutineDispatcher loadingDispatcher;
    private final ReadOnlyProperty textFeedback$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* JADX WARN: Multi-variable type inference failed */
        public final TextFeedbackViewModel load(TextFeedbackModel textFeedbackModel, Context context) {
            if (textFeedbackModel instanceof TextFeedbackModel.NoFeedback) {
                return TextFeedbackViewModel.NoFeedback.INSTANCE;
            }
            if (!(textFeedbackModel instanceof TextFeedbackModel.TextFeedback)) {
                if (textFeedbackModel instanceof TextFeedbackModel.LoadedTextFeedback) {
                    TextFeedbackModel.LoadedTextFeedback loadedTextFeedback = (TextFeedbackModel.LoadedTextFeedback) textFeedbackModel;
                    return new TextFeedbackViewModel.LoadedTextFeedback(loadedTextFeedback.getLabel(), loadedTextFeedback.getIcon());
                }
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            TextFeedbackModel.TextFeedback textFeedback = (TextFeedbackModel.TextFeedback) textFeedbackModel;
            String string = context.getString(textFeedback.getNameResId());
            Drawable drawable = context.getDrawable(textFeedback.getIconResId());
            drawable.getClass();
            if (drawable instanceof Animatable) {
                Animatable animatable = (Animatable) drawable;
                animatable.start();
                animatable.stop();
            }
            return new TextFeedbackViewModel.LoadedTextFeedback(string, new Icon.Loaded(drawable, (ContentDescription) null, Integer.valueOf(textFeedback.getIconResId()), 8));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        TextFeedbackContentViewModel create(Context context);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(TextFeedbackContentViewModel.class, "textFeedback", "getTextFeedback()Lcom/android/systemui/qs/panels/ui/viewmodel/TextFeedbackViewModel;", 0);
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
        Companion = new Companion();
    }

    public TextFeedbackContentViewModel(TextFeedbackInteractor textFeedbackInteractor, CoroutineDispatcher coroutineDispatcher, Context context) {
        super(3, null, false);
        this.interactor = textFeedbackInteractor;
        this.loadingDispatcher = coroutineDispatcher;
        this.context = context;
        Flow textFeedback = textFeedbackInteractor.getTextFeedback();
        TextFeedbackContentViewModel$special$$inlined$map$1 textFeedbackContentViewModel$special$$inlined$map$1 = new TextFeedbackContentViewModel$special$$inlined$map$1();
        textFeedbackContentViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = textFeedback;
        textFeedbackContentViewModel$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.textFeedback$delegate = hydratedStateOf(FlowKt.flowOn(textFeedbackContentViewModel$special$$inlined$map$1, coroutineDispatcher), (Flow) TextFeedbackViewModel.NoFeedback.INSTANCE).provideDelegate(this, $$delegatedProperties[0]);
    }

    public final TextFeedbackViewModel getTextFeedback() {
        return (TextFeedbackViewModel) this.textFeedback$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final void requestShowFeedback(TileSpec tileSpec) {
        this.interactor.requestShowFeedback(tileSpec);
    }
}
