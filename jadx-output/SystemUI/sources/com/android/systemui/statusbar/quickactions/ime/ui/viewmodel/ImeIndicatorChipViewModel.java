package com.android.systemui.statusbar.quickactions.ime.ui.viewmodel;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.common.shared.model.IconKt;
import com.android.systemui.inputmethod.data.model.InputMethodModel;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.statusbar.quickactions.domain.interactor.QuickActionsInteractor;
import com.android.systemui.statusbar.quickactions.ime.domain.interactor.ImeIndicatorChipInteractor;
import com.android.systemui.statusbar.quickactions.ime.shared.model.ImeIndicatorChipModel;
import com.android.systemui.statusbar.quickactions.popups.ui.viewmodel.StatusBarPopupChipViewModel;
import com.android.systemui.statusbar.quickactions.shared.model.ChipContent;
import com.android.systemui.statusbar.quickactions.shared.model.QuickActionChipId;
import com.android.systemui.statusbar.quickactions.shared.model.QuickActionChipModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ImeIndicatorChipViewModel extends HydratedActivatable implements StatusBarPopupChipViewModel {
    private final State chip$delegate;
    private final Context context;
    public final int displayId;
    private final ImeIndicatorChipInteractor imeIndicatorChipInteractor;
    private final QuickActionsInteractor quickActionsInteractor;
    private final SceneInteractor sceneInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        ImeIndicatorChipViewModel create(int i);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.quickactions.ime.ui.viewmodel.ImeIndicatorChipViewModel$onActivated$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.quickactions.ime.ui.viewmodel.ImeIndicatorChipViewModel$onActivated$2$2, reason: invalid class name and collision with other inner class name */
        public final class C05732 implements FlowCollector {
            public /* synthetic */ ImeIndicatorChipViewModel this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                ImeIndicatorChipViewModel imeIndicatorChipViewModel = this.this$0;
                if (zBooleanValue) {
                    imeIndicatorChipViewModel.imeIndicatorChipInteractor.hideInputMethodPicker(imeIndicatorChipViewModel.displayId);
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ImeIndicatorChipViewModel.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ImeIndicatorChipViewModel imeIndicatorChipViewModel = ImeIndicatorChipViewModel.this;
                ImeIndicatorChipViewModel$onActivated$2$$ExternalSyntheticLambda0 imeIndicatorChipViewModel$onActivated$2$$ExternalSyntheticLambda0 = new ImeIndicatorChipViewModel$onActivated$2$$ExternalSyntheticLambda0();
                imeIndicatorChipViewModel$onActivated$2$$ExternalSyntheticLambda0.f$0 = imeIndicatorChipViewModel;
                VarHandle.storeStoreFence();
                Flow flowSnapshotFlow = SnapshotStateKt.snapshotFlow(imeIndicatorChipViewModel$onActivated$2$$ExternalSyntheticLambda0);
                ImeIndicatorChipViewModel imeIndicatorChipViewModel2 = ImeIndicatorChipViewModel.this;
                C05732 c05732 = new C05732();
                c05732.this$0 = imeIndicatorChipViewModel2;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowSnapshotFlow.collect(c05732, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public static Unit $r8$lambda$UUvVafPFP31IWvR6lvSywVwVCc0(ImeIndicatorChipViewModel imeIndicatorChipViewModel) {
        imeIndicatorChipViewModel.imeIndicatorChipInteractor.toggleInputMethodPicker(imeIndicatorChipViewModel.displayId);
        return Unit.INSTANCE;
    }

    public ImeIndicatorChipViewModel(Context context, int i, SceneInteractor sceneInteractor, QuickActionsInteractor quickActionsInteractor, ImeIndicatorChipInteractor imeIndicatorChipInteractor) {
        super(3, null, false);
        this.context = context;
        this.displayId = i;
        this.sceneInteractor = sceneInteractor;
        this.quickActionsInteractor = quickActionsInteractor;
        this.imeIndicatorChipInteractor = imeIndicatorChipInteractor;
        StateFlow chipModel = imeIndicatorChipInteractor.getChipModel();
        ImeIndicatorChipViewModel$special$$inlined$map$1 imeIndicatorChipViewModel$special$$inlined$map$1 = new ImeIndicatorChipViewModel$special$$inlined$map$1();
        imeIndicatorChipViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = chipModel;
        imeIndicatorChipViewModel$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.chip$delegate = hydratedStateOf(imeIndicatorChipViewModel$special$$inlined$map$1, "imeIndicatorChip", new QuickActionChipModel.Hidden(QuickActionChipId.ImeIndicator.INSTANCE, true));
    }

    public static final QuickActionChipModel access$toChipModel(ImeIndicatorChipViewModel imeIndicatorChipViewModel, ImeIndicatorChipModel imeIndicatorChipModel) {
        ChipContent iconOnly;
        ChipContent text;
        InputMethodModel.SubtypeIcon icon;
        Drawable drawableLoadDrawable;
        if (!imeIndicatorChipModel.isVisible) {
            return new QuickActionChipModel.Hidden(QuickActionChipId.ImeIndicator.INSTANCE, true);
        }
        InputMethodModel.Subtype selectedSubtype = imeIndicatorChipModel.getSelectedSubtype();
        Icon.Loaded loadedAsIcon$default = (selectedSubtype == null || (icon = selectedSubtype.getIcon()) == null || (drawableLoadDrawable = android.graphics.drawable.Icon.createWithResource(icon.getPackageName(), icon.getResId()).loadDrawable(imeIndicatorChipViewModel.context)) == null) ? null : IconKt.asIcon$default(drawableLoadDrawable, null, Integer.valueOf(icon.getResId()), icon.getPackageName(), 1);
        if (loadedAsIcon$default != null) {
            iconOnly = new ChipContent.IconOnly(loadedAsIcon$default);
        } else {
            String shortLabel = selectedSubtype != null ? selectedSubtype.getShortLabel() : null;
            if (shortLabel != null && !StringsKt__StringsKt.isBlank(shortLabel)) {
                selectedSubtype.getClass();
                String shortLabel2 = selectedSubtype.getShortLabel();
                shortLabel2.getClass();
                text = new ChipContent.Text(shortLabel2);
                QuickActionChipId.ImeIndicator imeIndicator = QuickActionChipId.ImeIndicator.INSTANCE;
                ImeIndicatorChipViewModel$$ExternalSyntheticLambda0 imeIndicatorChipViewModel$$ExternalSyntheticLambda0 = new ImeIndicatorChipViewModel$$ExternalSyntheticLambda0();
                imeIndicatorChipViewModel$$ExternalSyntheticLambda0.f$0 = imeIndicatorChipViewModel;
                VarHandle.storeStoreFence();
                return new QuickActionChipModel.LaunchChip(imeIndicator, text, imeIndicatorChipViewModel$$ExternalSyntheticLambda0, false, new ContentDescription.Resource(R.string.accessibility_status_bar_input_method_indicator));
            }
            iconOnly = new ChipContent.IconOnly(new Icon.Resource(R.drawable.ic_keyboard, new ContentDescription.Resource(R.string.accessibility_status_bar_input_method_indicator)));
        }
        text = iconOnly;
        QuickActionChipId.ImeIndicator imeIndicator2 = QuickActionChipId.ImeIndicator.INSTANCE;
        ImeIndicatorChipViewModel$$ExternalSyntheticLambda0 imeIndicatorChipViewModel$$ExternalSyntheticLambda02 = new ImeIndicatorChipViewModel$$ExternalSyntheticLambda0();
        imeIndicatorChipViewModel$$ExternalSyntheticLambda02.f$0 = imeIndicatorChipViewModel;
        VarHandle.storeStoreFence();
        return new QuickActionChipModel.LaunchChip(imeIndicator2, text, imeIndicatorChipViewModel$$ExternalSyntheticLambda02, false, new ContentDescription.Resource(R.string.accessibility_status_bar_input_method_indicator));
    }

    @Override // com.android.systemui.statusbar.quickactions.popups.ui.viewmodel.StatusBarPopupChipViewModel
    public QuickActionChipModel getChip() {
        return (QuickActionChipModel) this.chip$delegate.getValue();
    }

    @Override // com.android.systemui.lifecycle.HydratedActivatable
    public Object onActivated(Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }
}
