package androidx.compose.foundation.text.contextmenu.internal;

import android.R;
import android.os.Handler;
import android.os.Looper;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.MutatorMutex;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuComponent;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuData;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuItem;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuKeys;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuSeparator;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuSession;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuTextClassificationItem;
import androidx.compose.foundation.text.contextmenu.provider.TextContextMenuDataProvider;
import androidx.compose.foundation.text.contextmenu.provider.TextContextMenuProvider;
import androidx.compose.runtime.snapshots.SnapshotStateObserver;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AndroidTextContextMenuToolbarProvider implements TextContextMenuProvider {
    private ActionMode actionMode;
    private final Function1 callbackInjector;
    private final Function0 coordinatesProvider;
    private Runnable finishActionModeRunnable;
    private final MutatorMutex mutatorMutex = new MutatorMutex();
    private final Function1 onDataChange;
    private final Function1 onPositionChange;
    private final SnapshotStateObserver snapshotStateObserver;
    private Runnable startActionModeRunnable;
    private final View view;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TextActionModeCallbackImpl implements TextActionModeCallback {
        private final Function0 dataBuilder;
        private Function0 positioner;
        private TextContextMenuData previousData;
        private final TextContextMenuSession session;
        private final View view;

        public TextActionModeCallbackImpl(TextContextMenuSession textContextMenuSession, Function0 function0, Function0 function02, View view) {
            this.session = textContextMenuSession;
            this.dataBuilder = function0;
            this.positioner = function02;
            this.view = view;
        }

        @Override // androidx.compose.foundation.text.contextmenu.internal.TextActionModeCallback
        public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
            return false;
        }

        @Override // androidx.compose.foundation.text.contextmenu.internal.TextActionModeCallback
        public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
            updateMenuItems(menu);
            return menu.size() > 0;
        }

        @Override // androidx.compose.foundation.text.contextmenu.internal.TextActionModeCallback
        public void onDestroyActionMode(ActionMode actionMode) {
            this.session.close();
        }

        @Override // androidx.compose.foundation.text.contextmenu.internal.TextActionModeCallback
        public Rect onGetContentRect(ActionMode actionMode, View view) {
            return (Rect) this.positioner.invoke();
        }

        @Override // androidx.compose.foundation.text.contextmenu.internal.TextActionModeCallback
        public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
            return updateMenuItems(menu);
        }

        public final boolean updateMenuItems(Menu menu) {
            TextContextMenuData textContextMenuData = (TextContextMenuData) this.dataBuilder.invoke();
            if (Intrinsics.areEqual(textContextMenuData, this.previousData)) {
                return false;
            }
            menu.clear();
            List<TextContextMenuComponent> components = textContextMenuData.getComponents();
            int size = components.size();
            int i = 1;
            int i2 = 1;
            for (int i3 = 0; i3 < size; i3++) {
                TextContextMenuComponent textContextMenuComponent = components.get(i3);
                if (textContextMenuComponent instanceof TextContextMenuItem) {
                    int i4 = i + 1;
                    Object key = textContextMenuComponent.getKey();
                    TextContextMenuKeys textContextMenuKeys = TextContextMenuKeys.INSTANCE;
                    TextContextMenuItem textContextMenuItem = (TextContextMenuItem) textContextMenuComponent;
                    MenuItem menuItemAdd = menu.add(i2, Intrinsics.areEqual(key, textContextMenuKeys.getCutKey()) ? R.id.cut : Intrinsics.areEqual(key, textContextMenuKeys.getCopyKey()) ? R.id.copy : Intrinsics.areEqual(key, textContextMenuKeys.getPasteKey()) ? R.id.paste : Intrinsics.areEqual(key, textContextMenuKeys.getSelectAllKey()) ? R.id.selectAll : Intrinsics.areEqual(key, textContextMenuKeys.getAutofillKey()) ? R.id.autofill : i, i, textContextMenuItem.getLabel());
                    menuItemAdd.setShowAsAction(2);
                    AndroidTextContextMenuToolbarProvider$TextActionModeCallbackImpl$$ExternalSyntheticLambda0 androidTextContextMenuToolbarProvider$TextActionModeCallbackImpl$$ExternalSyntheticLambda0 = new AndroidTextContextMenuToolbarProvider$TextActionModeCallbackImpl$$ExternalSyntheticLambda0();
                    androidTextContextMenuToolbarProvider$TextActionModeCallbackImpl$$ExternalSyntheticLambda0.f$0 = textContextMenuItem;
                    androidTextContextMenuToolbarProvider$TextActionModeCallbackImpl$$ExternalSyntheticLambda0.f$1 = this;
                    VarHandle.storeStoreFence();
                    menuItemAdd.setOnMenuItemClickListener(androidTextContextMenuToolbarProvider$TextActionModeCallbackImpl$$ExternalSyntheticLambda0);
                    i = i4;
                } else if (textContextMenuComponent instanceof TextContextMenuTextClassificationItem) {
                    TextContextMenuTextClassificationItem textContextMenuTextClassificationItem = (TextContextMenuTextClassificationItem) textContextMenuComponent;
                    TextToolbarHelperApi28.INSTANCE.addMenuItem(menu, i, this.view.getContext(), textContextMenuTextClassificationItem.getTextClassification(), textContextMenuTextClassificationItem.getIndex());
                    i++;
                } else if (textContextMenuComponent instanceof TextContextMenuSeparator) {
                    i2++;
                }
            }
            return true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TextContextMenuSessionImpl implements TextContextMenuSession {
        private final Channel channel = ChannelKt.Channel$default(0, 7, null);

        public final Object awaitClose(Continuation continuation) {
            Object objReceive = this.channel.receive(continuation);
            return objReceive == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objReceive : Unit.INSTANCE;
        }

        @Override // androidx.compose.foundation.text.contextmenu.data.TextContextMenuSession
        public final void close() {
            this.channel.mo11133trySendJP2dKIU(Unit.INSTANCE);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.text.contextmenu.internal.AndroidTextContextMenuToolbarProvider$showTextContextMenu$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function1 {
        final /* synthetic */ TextContextMenuDataProvider $dataProvider;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(TextContextMenuDataProvider textContextMenuDataProvider, Continuation continuation) {
            super(1, continuation);
            this.$dataProvider = textContextMenuDataProvider;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AndroidTextContextMenuToolbarProvider.this.new AnonymousClass2(this.$dataProvider, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((AnonymousClass2) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Looper looperMyLooper;
            Handler handler;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            int i2 = 1;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    TextContextMenuSessionImpl textContextMenuSessionImpl = new TextContextMenuSessionImpl();
                    TextActionModeCallback textActionModeCallbackAccess$createActionModeCallback = AndroidTextContextMenuToolbarProvider.access$createActionModeCallback(AndroidTextContextMenuToolbarProvider.this, textContextMenuSessionImpl, this.$dataProvider);
                    Looper looperMyLooper2 = Looper.myLooper();
                    Handler handler2 = AndroidTextContextMenuToolbarProvider.this.view.getHandler();
                    Looper looper = handler2 != null ? handler2.getLooper() : null;
                    AndroidTextContextMenuToolbarProvider androidTextContextMenuToolbarProvider = AndroidTextContextMenuToolbarProvider.this;
                    if (looperMyLooper2 != looper) {
                        Runnable runnable = androidTextContextMenuToolbarProvider.startActionModeRunnable;
                        if (runnable == null) {
                            AndroidTextContextMenuToolbarProvider androidTextContextMenuToolbarProvider2 = AndroidTextContextMenuToolbarProvider.this;
                            AndroidTextContextMenuToolbarProvider$showTextContextMenu$2$$ExternalSyntheticLambda0 androidTextContextMenuToolbarProvider$showTextContextMenu$2$$ExternalSyntheticLambda0 = new AndroidTextContextMenuToolbarProvider$showTextContextMenu$2$$ExternalSyntheticLambda0();
                            androidTextContextMenuToolbarProvider$showTextContextMenu$2$$ExternalSyntheticLambda0.f$0 = androidTextContextMenuToolbarProvider2;
                            androidTextContextMenuToolbarProvider$showTextContextMenu$2$$ExternalSyntheticLambda0.f$1 = textActionModeCallbackAccess$createActionModeCallback;
                            androidTextContextMenuToolbarProvider$showTextContextMenu$2$$ExternalSyntheticLambda0.f$2 = textContextMenuSessionImpl;
                            VarHandle.storeStoreFence();
                            androidTextContextMenuToolbarProvider2.startActionModeRunnable = androidTextContextMenuToolbarProvider$showTextContextMenu$2$$ExternalSyntheticLambda0;
                            runnable = androidTextContextMenuToolbarProvider$showTextContextMenu$2$$ExternalSyntheticLambda0;
                        }
                        Boxing.boxBoolean(AndroidTextContextMenuToolbarProvider.this.view.post(runnable));
                    } else {
                        ActionMode actionModeStartActionMode = TextToolbarHelper.INSTANCE.startActionMode(androidTextContextMenuToolbarProvider.view, textActionModeCallbackAccess$createActionModeCallback);
                        if (actionModeStartActionMode == null) {
                            return Unit.INSTANCE;
                        }
                        androidTextContextMenuToolbarProvider.actionMode = actionModeStartActionMode;
                    }
                    this.label = 1;
                    if (textContextMenuSessionImpl.awaitClose(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Looper looper2 = handler != null ? handler.getLooper() : null;
                AndroidTextContextMenuToolbarProvider androidTextContextMenuToolbarProvider3 = AndroidTextContextMenuToolbarProvider.this;
                if (looperMyLooper != looper2) {
                    Runnable runnable2 = androidTextContextMenuToolbarProvider3.finishActionModeRunnable;
                    if (runnable2 == null) {
                        AndroidTextContextMenuToolbarProvider androidTextContextMenuToolbarProvider4 = AndroidTextContextMenuToolbarProvider.this;
                        AndroidTextContextMenuToolbarProvider$$ExternalSyntheticLambda5 androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda5 = new AndroidTextContextMenuToolbarProvider$$ExternalSyntheticLambda5(i2);
                        androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda5.f$0 = androidTextContextMenuToolbarProvider4;
                        VarHandle.storeStoreFence();
                        androidTextContextMenuToolbarProvider4.finishActionModeRunnable = androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda5;
                        runnable2 = androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda5;
                    }
                    Boxing.boxBoolean(AndroidTextContextMenuToolbarProvider.this.view.post(runnable2));
                } else {
                    ActionMode actionMode = androidTextContextMenuToolbarProvider3.actionMode;
                    if (actionMode != null) {
                        actionMode.finish();
                    }
                }
                Runnable runnable3 = AndroidTextContextMenuToolbarProvider.this.startActionModeRunnable;
                if (runnable3 != null) {
                    Boxing.boxBoolean(AndroidTextContextMenuToolbarProvider.this.view.removeCallbacks(runnable3));
                }
                AndroidTextContextMenuToolbarProvider.this.actionMode = null;
                return Unit.INSTANCE;
            } finally {
                AndroidTextContextMenuToolbarProvider.this.snapshotStateObserver.clear();
                looperMyLooper = Looper.myLooper();
                handler = AndroidTextContextMenuToolbarProvider.this.view.getHandler();
                Looper looper3 = handler != null ? handler.getLooper() : null;
                AndroidTextContextMenuToolbarProvider androidTextContextMenuToolbarProvider5 = AndroidTextContextMenuToolbarProvider.this;
                if (looperMyLooper != looper3) {
                    Runnable runnable4 = androidTextContextMenuToolbarProvider5.finishActionModeRunnable;
                    if (runnable4 == null) {
                        AndroidTextContextMenuToolbarProvider androidTextContextMenuToolbarProvider6 = AndroidTextContextMenuToolbarProvider.this;
                        AndroidTextContextMenuToolbarProvider$$ExternalSyntheticLambda5 androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda52 = new AndroidTextContextMenuToolbarProvider$$ExternalSyntheticLambda5(i2);
                        androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda52.f$0 = androidTextContextMenuToolbarProvider6;
                        VarHandle.storeStoreFence();
                        androidTextContextMenuToolbarProvider6.finishActionModeRunnable = androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda52;
                        runnable4 = androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda52;
                    }
                    Boxing.boxBoolean(AndroidTextContextMenuToolbarProvider.this.view.post(runnable4));
                } else {
                    ActionMode actionMode2 = androidTextContextMenuToolbarProvider5.actionMode;
                    if (actionMode2 != null) {
                        actionMode2.finish();
                    }
                }
                Runnable runnable5 = AndroidTextContextMenuToolbarProvider.this.startActionModeRunnable;
                if (runnable5 != null) {
                    Boxing.boxBoolean(AndroidTextContextMenuToolbarProvider.this.view.removeCallbacks(runnable5));
                }
                AndroidTextContextMenuToolbarProvider.this.actionMode = null;
            }
        }
    }

    public static Rect $r8$lambda$Cfpo3oI6Ck2NUMffxZjiC04vOlY(AndroidTextContextMenuToolbarProvider androidTextContextMenuToolbarProvider, TextContextMenuDataProvider textContextMenuDataProvider) {
        Object objInvoke = androidTextContextMenuToolbarProvider.coordinatesProvider.invoke();
        if (!((LayoutCoordinates) objInvoke).isAttached$1()) {
            objInvoke = null;
        }
        LayoutCoordinates layoutCoordinates = (LayoutCoordinates) objInvoke;
        return layoutCoordinates == null ? Rect.Companion.getZero() : textContextMenuDataProvider.contentBounds(layoutCoordinates).m2858translatek4lQ0M(LayoutCoordinatesKt.positionInRoot(layoutCoordinates));
    }

    /* renamed from: $r8$lambda$H53qh-yRZG4OwJUidlSgQaWuEDE, reason: not valid java name */
    public static Unit m791$r8$lambda$H53qhyRZG4OwJUidlSgQaWuEDE(AndroidTextContextMenuToolbarProvider androidTextContextMenuToolbarProvider) {
        ActionMode actionMode = androidTextContextMenuToolbarProvider.actionMode;
        if (actionMode != null) {
            actionMode.invalidate();
        }
        return Unit.INSTANCE;
    }

    public static Rect $r8$lambda$TLtsCLZozyoJ4DhQ9GMk9GstzEQ(AndroidTextContextMenuToolbarProvider androidTextContextMenuToolbarProvider, TextContextMenuDataProvider textContextMenuDataProvider) {
        Function1 function1 = androidTextContextMenuToolbarProvider.onPositionChange;
        AndroidTextContextMenuToolbarProvider$$ExternalSyntheticLambda3 androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda3 = new AndroidTextContextMenuToolbarProvider$$ExternalSyntheticLambda3(2);
        androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda3.f$0 = androidTextContextMenuToolbarProvider;
        androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda3.f$1 = textContextMenuDataProvider;
        VarHandle.storeStoreFence();
        return (Rect) androidTextContextMenuToolbarProvider.observeReadsAndGet("positioner", function1, androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda3);
    }

    public static TextContextMenuData $r8$lambda$VrYHnzK78ls37VpIul0c3Gq6bsw(AndroidTextContextMenuToolbarProvider androidTextContextMenuToolbarProvider, TextContextMenuDataProvider textContextMenuDataProvider) {
        Function1 function1 = androidTextContextMenuToolbarProvider.onDataChange;
        AndroidTextContextMenuToolbarProvider$$ExternalSyntheticLambda6 androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda6 = new AndroidTextContextMenuToolbarProvider$$ExternalSyntheticLambda6();
        androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda6.f$0 = textContextMenuDataProvider;
        VarHandle.storeStoreFence();
        return (TextContextMenuData) androidTextContextMenuToolbarProvider.observeReadsAndGet("dataBuilder", function1, androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda6);
    }

    public static Unit $r8$lambda$WX80626lK817Gm75xehqt81saFc(AndroidTextContextMenuToolbarProvider androidTextContextMenuToolbarProvider) {
        ActionMode actionMode = androidTextContextMenuToolbarProvider.actionMode;
        if (actionMode != null) {
            TextToolbarHelper.INSTANCE.invalidateContentRect(actionMode);
        }
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$_W3Gfbx93tFUNYO17wVYU0dLSr4(AndroidTextContextMenuToolbarProvider androidTextContextMenuToolbarProvider, Function0 function0) {
        Handler handler = androidTextContextMenuToolbarProvider.view.getHandler();
        if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
            function0.invoke();
        } else {
            Handler handler2 = androidTextContextMenuToolbarProvider.view.getHandler();
            if (handler2 != null) {
                AndroidTextContextMenuToolbarProvider$$ExternalSyntheticLambda5 androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda5 = new AndroidTextContextMenuToolbarProvider$$ExternalSyntheticLambda5(0);
                androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda5.f$0 = function0;
                VarHandle.storeStoreFence();
                handler2.post(androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda5);
            }
        }
        return Unit.INSTANCE;
    }

    public AndroidTextContextMenuToolbarProvider(View view, Function1 function1, Function0 function0) {
        this.view = view;
        this.callbackInjector = function1;
        this.coordinatesProvider = function0;
        AndroidTextContextMenuToolbarProvider$$ExternalSyntheticLambda0 androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda0 = new AndroidTextContextMenuToolbarProvider$$ExternalSyntheticLambda0(0);
        androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.snapshotStateObserver = new SnapshotStateObserver(androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda0);
        AndroidTextContextMenuToolbarProvider$$ExternalSyntheticLambda0 androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda02 = new AndroidTextContextMenuToolbarProvider$$ExternalSyntheticLambda0(1);
        androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.onDataChange = androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda02;
        AndroidTextContextMenuToolbarProvider$$ExternalSyntheticLambda0 androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda03 = new AndroidTextContextMenuToolbarProvider$$ExternalSyntheticLambda0(2);
        androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.onPositionChange = androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda03;
    }

    public static final TextActionModeCallback access$createActionModeCallback(AndroidTextContextMenuToolbarProvider androidTextContextMenuToolbarProvider, TextContextMenuSessionImpl textContextMenuSessionImpl, TextContextMenuDataProvider textContextMenuDataProvider) {
        TextActionModeCallback textActionModeCallback;
        androidTextContextMenuToolbarProvider.getClass();
        AndroidTextContextMenuToolbarProvider$$ExternalSyntheticLambda3 androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda3 = new AndroidTextContextMenuToolbarProvider$$ExternalSyntheticLambda3(0);
        androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda3.f$0 = androidTextContextMenuToolbarProvider;
        androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda3.f$1 = textContextMenuDataProvider;
        VarHandle.storeStoreFence();
        AndroidTextContextMenuToolbarProvider$$ExternalSyntheticLambda3 androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda32 = new AndroidTextContextMenuToolbarProvider$$ExternalSyntheticLambda3(1);
        androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda32.f$0 = androidTextContextMenuToolbarProvider;
        androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda32.f$1 = textContextMenuDataProvider;
        VarHandle.storeStoreFence();
        TextActionModeCallbackImpl textActionModeCallbackImpl = new TextActionModeCallbackImpl(textContextMenuSessionImpl, androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda3, androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda32, androidTextContextMenuToolbarProvider.view);
        Function1 function1 = androidTextContextMenuToolbarProvider.callbackInjector;
        return (function1 == null || (textActionModeCallback = (TextActionModeCallback) function1.invoke(textActionModeCallbackImpl)) == null) ? textActionModeCallbackImpl : textActionModeCallback;
    }

    public final void dispose() {
        this.snapshotStateObserver.stop();
        this.snapshotStateObserver.clear();
        ActionMode actionMode = this.actionMode;
        if (actionMode != null) {
            actionMode.finish();
        }
        this.actionMode = null;
    }

    public final Object observeReadsAndGet(Object obj, Function1 function1, Function0 function0) {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        SnapshotStateObserver snapshotStateObserver = this.snapshotStateObserver;
        AndroidTextContextMenuToolbarProvider$$ExternalSyntheticLambda3 androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda3 = new AndroidTextContextMenuToolbarProvider$$ExternalSyntheticLambda3(3);
        androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda3.f$0 = ref$ObjectRef;
        androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda3.f$1 = function0;
        VarHandle.storeStoreFence();
        snapshotStateObserver.observeReads(obj, function1, androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda3);
        T t = ref$ObjectRef.element;
        return t == 0 ? Unit.INSTANCE : t;
    }

    @Override // androidx.compose.foundation.text.contextmenu.provider.TextContextMenuProvider
    public Object showTextContextMenu(TextContextMenuDataProvider textContextMenuDataProvider, Continuation continuation) {
        Object objMutate = this.mutatorMutex.mutate(MutatePriority.Default, new AnonymousClass2(textContextMenuDataProvider, null), continuation);
        return objMutate == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMutate : Unit.INSTANCE;
    }

    public final void start() {
        this.snapshotStateObserver.start();
    }
}
