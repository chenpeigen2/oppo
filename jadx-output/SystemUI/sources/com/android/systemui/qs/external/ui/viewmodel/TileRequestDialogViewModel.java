package com.android.systemui.qs.external.ui.viewmodel;

import android.app.IUriGrantsManager;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.android.systemui.R;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.qs.external.TileData;
import com.android.systemui.qs.panels.ui.viewmodel.IconProvider;
import com.android.systemui.qs.panels.ui.viewmodel.TileUiState;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TileRequestDialogViewModel extends ExclusiveActivatable {
    public static final Companion Companion = new Companion();
    private static final QSTile.Icon defaultIcon = QSTileImpl.ResourceIcon.get(R.drawable.android);
    private final MutableState _icon$delegate = SnapshotStateKt.mutableStateOf(defaultIcon, SnapshotStateKt.structuralEqualityPolicy());
    private final CoroutineDispatcher backgroundDispatcher;
    private final Context dialogContext;
    private final IUriGrantsManager iUriGrantsManager;
    private final State iconProvider$delegate;
    private final TileData tileData;
    private final State uiState$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        TileRequestDialogViewModel create(Context context, TileData tileData);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.external.ui.viewmodel.TileRequestDialogViewModel$onActivated$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return TileRequestDialogViewModel.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Drawable drawableLoadDrawableCheckingUriGrant;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            Icon icon = TileRequestDialogViewModel.this.tileData.getIcon();
            if (icon == null || (drawableLoadDrawableCheckingUriGrant = icon.loadDrawableCheckingUriGrant(TileRequestDialogViewModel.this.dialogContext, TileRequestDialogViewModel.this.iUriGrantsManager, TileRequestDialogViewModel.this.tileData.getCallingUid(), TileRequestDialogViewModel.this.tileData.getPackageName())) == null) {
                return null;
            }
            TileRequestDialogViewModel.this.set_icon(new QSTileImpl.DrawableIcon(drawableLoadDrawableCheckingUriGrant));
            return Unit.INSTANCE;
        }
    }

    public TileRequestDialogViewModel(IUriGrantsManager iUriGrantsManager, CoroutineDispatcher coroutineDispatcher, Context context, TileData tileData) {
        this.iUriGrantsManager = iUriGrantsManager;
        this.backgroundDispatcher = coroutineDispatcher;
        this.dialogContext = context;
        this.tileData = tileData;
        TileRequestDialogViewModel$$ExternalSyntheticLambda0 tileRequestDialogViewModel$$ExternalSyntheticLambda0 = new TileRequestDialogViewModel$$ExternalSyntheticLambda0(0);
        tileRequestDialogViewModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.uiState$delegate = SnapshotStateKt.derivedStateOf(tileRequestDialogViewModel$$ExternalSyntheticLambda0);
        TileRequestDialogViewModel$$ExternalSyntheticLambda0 tileRequestDialogViewModel$$ExternalSyntheticLambda02 = new TileRequestDialogViewModel$$ExternalSyntheticLambda0(1);
        tileRequestDialogViewModel$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.iconProvider$delegate = SnapshotStateKt.derivedStateOf(tileRequestDialogViewModel$$ExternalSyntheticLambda02);
    }

    private final QSTile.State getState() {
        QSTile.State state = new QSTile.State();
        state.label = this.tileData.getLabel();
        state.handlesLongClick = false;
        state.icon = get_icon();
        return state;
    }

    private final QSTile.Icon get_icon() {
        return (QSTile.Icon) this._icon$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void set_icon(QSTile.Icon icon) {
        this._icon$delegate.setValue(icon);
    }

    public final IconProvider getIconProvider() {
        return (IconProvider) this.iconProvider$delegate.getValue();
    }

    public final TileUiState getUiState() {
        return (TileUiState) this.uiState$delegate.getValue();
    }

    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    public Object onActivated(Continuation continuation) {
        return BuildersKt.withContext(this.backgroundDispatcher, new AnonymousClass2(null), continuation);
    }
}
