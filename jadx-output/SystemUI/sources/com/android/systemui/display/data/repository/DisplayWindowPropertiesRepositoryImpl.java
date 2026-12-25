package com.android.systemui.display.data.repository;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.WindowManager;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.CoreStartable;
import com.android.systemui.R;
import com.android.systemui.display.shared.model.DisplayWindowProperties;
import com.android.systemui.utils.windowmanager.WindowManagerUtils;
import com.google.common.collect.HashBasedTable;
import com.google.common.collect.StandardTable;
import com.google.common.collect.Table;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DisplayWindowPropertiesRepositoryImpl implements DisplayWindowPropertiesRepository, CoreStartable {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String TAG = "DisplayWindowPropsRepo";
    private final CoroutineScope backgroundApplicationScope;
    private final DisplayRepository displayRepository;
    private final Context globalContext;
    private final LayoutInflater globalLayoutInflater;
    private final WindowManager globalWindowManager;
    private final Table properties = HashBasedTable.create();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.display.data.repository.DisplayWindowPropertiesRepositoryImpl$start$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.display.data.repository.DisplayWindowPropertiesRepositoryImpl$start$1$1, reason: invalid class name and collision with other inner class name */
        public final class C01801 implements FlowCollector {
            public /* synthetic */ DisplayWindowPropertiesRepositoryImpl this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                int iIntValue = ((Number) obj).intValue();
                Table table = this.this$0.properties;
                Integer numBoxInt = Boxing.boxInt(iIntValue);
                HashBasedTable hashBasedTable = (HashBasedTable) table;
                hashBasedTable.getClass();
                new StandardTable.Row(hashBasedTable, numBoxInt).clear();
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DisplayWindowPropertiesRepositoryImpl.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow displayRemovalEvent = DisplayWindowPropertiesRepositoryImpl.this.displayRepository.getDisplayRemovalEvent();
                DisplayWindowPropertiesRepositoryImpl displayWindowPropertiesRepositoryImpl = DisplayWindowPropertiesRepositoryImpl.this;
                C01801 c01801 = new C01801();
                c01801.this$0 = displayWindowPropertiesRepositoryImpl;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (displayRemovalEvent.collect(c01801, this) == coroutine_suspended) {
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

    public DisplayWindowPropertiesRepositoryImpl(CoroutineScope coroutineScope, Context context, WindowManager windowManager, LayoutInflater layoutInflater, DisplayRepository displayRepository) {
        this.backgroundApplicationScope = coroutineScope;
        this.globalContext = context;
        this.globalWindowManager = windowManager;
        this.globalLayoutInflater = layoutInflater;
        this.displayRepository = displayRepository;
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.write("perDisplayContexts: " + this.properties);
    }

    @Override // com.android.systemui.display.data.repository.DisplayWindowPropertiesRepository
    public DisplayWindowProperties get(int i, int i2) {
        Object obj;
        Object obj2;
        int i3;
        DisplayWindowProperties displayWindowProperties;
        Display display = this.displayRepository.getDisplay(i);
        if (display == null) {
            return null;
        }
        Table table = this.properties;
        Integer numValueOf = Integer.valueOf(i);
        Integer numValueOf2 = Integer.valueOf(i2);
        HashBasedTable hashBasedTable = (HashBasedTable) table;
        hashBasedTable.getClass();
        try {
            obj = hashBasedTable.rowMap().get(numValueOf);
        } catch (ClassCastException | NullPointerException unused) {
            obj = null;
        }
        Map map = (Map) obj;
        if (map == null) {
            obj2 = null;
        } else {
            try {
                obj2 = map.get(numValueOf2);
            } catch (ClassCastException | NullPointerException unused2) {
            }
        }
        DisplayWindowProperties displayWindowProperties2 = (DisplayWindowProperties) obj2;
        if (displayWindowProperties2 != null) {
            return displayWindowProperties2;
        }
        int displayId = display.getDisplayId();
        Context context = this.globalContext;
        if (displayId == 0) {
            i3 = i2;
            displayWindowProperties = new DisplayWindowProperties(displayId, i3, context, this.globalWindowManager, this.globalLayoutInflater);
        } else {
            i3 = i2;
            Context contextCreateWindowContext = context.createWindowContext(display, i3, Bundle.EMPTY);
            contextCreateWindowContext.setTheme(R.style.Theme_SystemUI);
            if (contextCreateWindowContext.getDisplayId() != display.getDisplayId()) {
                Log.e(TAG, "Returning null because the new context doesn't have the desired display id " + display.getDisplayId() + ". Display was already removed.");
                displayWindowProperties = null;
            } else {
                WindowManager windowManager = WindowManagerUtils.getWindowManager(contextCreateWindowContext);
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(contextCreateWindowContext);
                layoutInflaterFrom.getClass();
                displayWindowProperties = new DisplayWindowProperties(displayId, i3, contextCreateWindowContext, windowManager, layoutInflaterFrom);
            }
        }
        if (displayWindowProperties == null) {
            return null;
        }
        ((HashBasedTable) this.properties).put(Integer.valueOf(i), Integer.valueOf(i3), displayWindowProperties);
        return displayWindowProperties;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        CoroutineTracingKt.launchTraced$default(this.backgroundApplicationScope, "DisplayWindowPropertiesRepositoryImpl#start", null, null, new AnonymousClass1(null), 6);
    }
}
