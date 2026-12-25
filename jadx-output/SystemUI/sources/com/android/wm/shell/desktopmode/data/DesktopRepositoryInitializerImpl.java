package com.android.wm.shell.desktopmode.data;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.ArrayMap;
import android.window.DesktopModeFlags;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLog;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.media.DynamicRouteAttributes$$ExternalSyntheticOutline0;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.data.DesktopRepositoryInitializer;
import com.android.wm.shell.desktopmode.data.persistence.Desktop;
import com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository;
import com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryState;
import com.android.wm.shell.desktopmode.data.persistence.DesktopTaskTilingState;
import com.android.wm.shell.desktopmode.data.persistence.PackageState;
import com.android.wm.shell.desktopmode.data.persistence.PreservedDisplay;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.shared.desktopmode.DesktopConfig;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DesktopRepositoryInitializerImpl implements DesktopRepositoryInitializer {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "DesktopRepositoryInitializerImpl";
    private final MutableStateFlow _isInitialized;
    private final Context context;
    private DesktopRepositoryInitializer.DeskRootHelper deskRootHelper = new SingleDeskRootHelper();
    private final DesktopConfig desktopConfig;
    private final DesktopState desktopState;
    private final DisplayController displayController;
    private final StateFlow isInitialized;
    private final CoroutineScope mainCoroutineScope;
    private final DesktopPersistentRepository persistentRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    final class DisplayRedirectResult {
        private final int newDisplayId;
        private final String newUniqueDisplayId;
        private final boolean preserveDesk;
        private final boolean transientDesk;

        public DisplayRedirectResult(int i, String str, boolean z, boolean z2) {
            this.newDisplayId = i;
            this.newUniqueDisplayId = str;
            this.preserveDesk = z;
            this.transientDesk = z2;
        }

        public static /* synthetic */ DisplayRedirectResult copy$default(DisplayRedirectResult displayRedirectResult, int i, String str, boolean z, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = displayRedirectResult.newDisplayId;
            }
            if ((i2 & 2) != 0) {
                str = displayRedirectResult.newUniqueDisplayId;
            }
            if ((i2 & 4) != 0) {
                z = displayRedirectResult.preserveDesk;
            }
            if ((i2 & 8) != 0) {
                z2 = displayRedirectResult.transientDesk;
            }
            return displayRedirectResult.copy(i, str, z, z2);
        }

        public final int component1() {
            return this.newDisplayId;
        }

        public final String component2() {
            return this.newUniqueDisplayId;
        }

        public final boolean component3() {
            return this.preserveDesk;
        }

        public final boolean component4() {
            return this.transientDesk;
        }

        public final DisplayRedirectResult copy(int i, String str, boolean z, boolean z2) {
            return new DisplayRedirectResult(i, str, z, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DisplayRedirectResult)) {
                return false;
            }
            DisplayRedirectResult displayRedirectResult = (DisplayRedirectResult) obj;
            return this.newDisplayId == displayRedirectResult.newDisplayId && Intrinsics.areEqual(this.newUniqueDisplayId, displayRedirectResult.newUniqueDisplayId) && this.preserveDesk == displayRedirectResult.preserveDesk && this.transientDesk == displayRedirectResult.transientDesk;
        }

        public final int getNewDisplayId() {
            return this.newDisplayId;
        }

        public final String getNewUniqueDisplayId() {
            return this.newUniqueDisplayId;
        }

        public final boolean getPreserveDesk() {
            return this.preserveDesk;
        }

        public final boolean getTransientDesk() {
            return this.transientDesk;
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.newDisplayId) * 31;
            String str = this.newUniqueDisplayId;
            return Boolean.hashCode(this.transientDesk) + ChangeSize$$ExternalSyntheticOutline0.m((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.preserveDesk);
        }

        public String toString() {
            int i = this.newDisplayId;
            String str = this.newUniqueDisplayId;
            return DynamicRouteAttributes$$ExternalSyntheticOutline0.m(", transientDesk=", ")", KeyguardLogger$$ExternalSyntheticOutline0.m(i, "DisplayRedirectResult(newDisplayId=", ", newUniqueDisplayId=", str, ", preserveDesk="), this.preserveDesk, this.transientDesk);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class SingleDeskRootHelper implements DesktopRepositoryInitializer.DeskRootHelper {
        @Override // com.android.wm.shell.desktopmode.data.DesktopRepositoryInitializer.DeskRootHelper
        public Object recreateDeskRoot(int i, int i2, int i3, Continuation continuation) {
            return Boxing.boxInt(i3);
        }

        @Override // com.android.wm.shell.desktopmode.data.DesktopRepositoryInitializer.DeskRootHelper
        public Object removeDeskRoots(List<DesktopRepositoryInitializer.DeskRootHelper.DeskRootRemovalRequest> list, Continuation continuation) {
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DesktopTaskTilingState.values().length];
            try {
                iArr[DesktopTaskTilingState.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DesktopTaskTilingState.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DesktopTaskTilingState.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.data.DesktopRepositoryInitializerImpl$getDesksToRestore$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DesktopRepositoryInitializerImpl.this.getDesksToRestore(null, 0, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.data.DesktopRepositoryInitializerImpl$initialize$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C18621 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $desktopSupportedOnDefaultDisplay;
        final /* synthetic */ DesktopUserRepositories $userRepositories;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18621(DesktopUserRepositories desktopUserRepositories, boolean z, Continuation continuation) {
            super(2, continuation);
            this.$userRepositories = desktopUserRepositories;
            this.$desktopSupportedOnDefaultDisplay = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DesktopRepositoryInitializerImpl.this.new C18621(this.$userRepositories, this.$desktopSupportedOnDefaultDisplay, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C18621) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:90:0x039a, code lost:
        
            if (r0.removeDeskRoots(r3, r18) == r10) goto L91;
         */
        /* JADX WARN: Removed duplicated region for block: B:106:0x0320 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:38:0x0165 A[Catch: all -> 0x0026, TRY_LEAVE, TryCatch #1 {all -> 0x0026, blocks: (B:7:0x001f, B:12:0x004b, B:42:0x0187, B:44:0x018d, B:47:0x01c8, B:50:0x01cd, B:54:0x01f8, B:58:0x0220, B:15:0x0080, B:18:0x00bc, B:21:0x00ec, B:24:0x010d, B:27:0x0131, B:30:0x013c, B:36:0x0161, B:38:0x0165, B:41:0x0175, B:33:0x0145), top: B:98:0x000a }] */
        /* JADX WARN: Removed duplicated region for block: B:41:0x0175 A[Catch: all -> 0x0026, TRY_ENTER, TryCatch #1 {all -> 0x0026, blocks: (B:7:0x001f, B:12:0x004b, B:42:0x0187, B:44:0x018d, B:47:0x01c8, B:50:0x01cd, B:54:0x01f8, B:58:0x0220, B:15:0x0080, B:18:0x00bc, B:21:0x00ec, B:24:0x010d, B:27:0x0131, B:30:0x013c, B:36:0x0161, B:38:0x0165, B:41:0x0175, B:33:0x0145), top: B:98:0x000a }] */
        /* JADX WARN: Removed duplicated region for block: B:44:0x018d A[Catch: all -> 0x0026, TryCatch #1 {all -> 0x0026, blocks: (B:7:0x001f, B:12:0x004b, B:42:0x0187, B:44:0x018d, B:47:0x01c8, B:50:0x01cd, B:54:0x01f8, B:58:0x0220, B:15:0x0080, B:18:0x00bc, B:21:0x00ec, B:24:0x010d, B:27:0x0131, B:30:0x013c, B:36:0x0161, B:38:0x0165, B:41:0x0175, B:33:0x0145), top: B:98:0x000a }] */
        /* JADX WARN: Removed duplicated region for block: B:49:0x01cc  */
        /* JADX WARN: Removed duplicated region for block: B:50:0x01cd A[Catch: all -> 0x0026, TryCatch #1 {all -> 0x0026, blocks: (B:7:0x001f, B:12:0x004b, B:42:0x0187, B:44:0x018d, B:47:0x01c8, B:50:0x01cd, B:54:0x01f8, B:58:0x0220, B:15:0x0080, B:18:0x00bc, B:21:0x00ec, B:24:0x010d, B:27:0x0131, B:30:0x013c, B:36:0x0161, B:38:0x0165, B:41:0x0175, B:33:0x0145), top: B:98:0x000a }] */
        /* JADX WARN: Removed duplicated region for block: B:56:0x0219  */
        /* JADX WARN: Removed duplicated region for block: B:57:0x021b  */
        /* JADX WARN: Removed duplicated region for block: B:63:0x0242 A[Catch: all -> 0x0254, LOOP:0: B:61:0x023c->B:63:0x0242, LOOP_END, TryCatch #0 {all -> 0x0254, blocks: (B:60:0x022b, B:61:0x023c, B:63:0x0242, B:66:0x0257, B:67:0x0267, B:69:0x026d, B:70:0x027f, B:71:0x0299, B:73:0x029f, B:76:0x02d8, B:77:0x02dd, B:79:0x02e3, B:82:0x0320, B:87:0x0360, B:89:0x036b), top: B:96:0x022b }] */
        /* JADX WARN: Removed duplicated region for block: B:69:0x026d A[Catch: all -> 0x0254, LOOP:1: B:67:0x0267->B:69:0x026d, LOOP_END, TryCatch #0 {all -> 0x0254, blocks: (B:60:0x022b, B:61:0x023c, B:63:0x0242, B:66:0x0257, B:67:0x0267, B:69:0x026d, B:70:0x027f, B:71:0x0299, B:73:0x029f, B:76:0x02d8, B:77:0x02dd, B:79:0x02e3, B:82:0x0320, B:87:0x0360, B:89:0x036b), top: B:96:0x022b }] */
        /* JADX WARN: Removed duplicated region for block: B:73:0x029f A[Catch: all -> 0x0254, TryCatch #0 {all -> 0x0254, blocks: (B:60:0x022b, B:61:0x023c, B:63:0x0242, B:66:0x0257, B:67:0x0267, B:69:0x026d, B:70:0x027f, B:71:0x0299, B:73:0x029f, B:76:0x02d8, B:77:0x02dd, B:79:0x02e3, B:82:0x0320, B:87:0x0360, B:89:0x036b), top: B:96:0x022b }] */
        /* JADX WARN: Removed duplicated region for block: B:79:0x02e3 A[Catch: all -> 0x0254, TryCatch #0 {all -> 0x0254, blocks: (B:60:0x022b, B:61:0x023c, B:63:0x0242, B:66:0x0257, B:67:0x0267, B:69:0x026d, B:70:0x027f, B:71:0x0299, B:73:0x029f, B:76:0x02d8, B:77:0x02dd, B:79:0x02e3, B:82:0x0320, B:87:0x0360, B:89:0x036b), top: B:96:0x022b }] */
        /* JADX WARN: Removed duplicated region for block: B:87:0x0360 A[Catch: all -> 0x0254, TryCatch #0 {all -> 0x0254, blocks: (B:60:0x022b, B:61:0x023c, B:63:0x0242, B:66:0x0257, B:67:0x0267, B:69:0x026d, B:70:0x027f, B:71:0x0299, B:73:0x029f, B:76:0x02d8, B:77:0x02dd, B:79:0x02e3, B:82:0x0320, B:87:0x0360, B:89:0x036b), top: B:96:0x022b }] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x01cc -> B:42:0x0187). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:85:0x0357 -> B:86:0x035b). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r19) throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 978
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.data.DesktopRepositoryInitializerImpl.C18621.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.data.DesktopRepositoryInitializerImpl$restoreDesktop$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C18631 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        public C18631(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DesktopRepositoryInitializerImpl.this.restoreDesktop(null, null, null, false, 0, null, false, null, this);
        }
    }

    public DesktopRepositoryInitializerImpl(Context context, DesktopPersistentRepository desktopPersistentRepository, @ShellMainThread CoroutineScope coroutineScope, DesktopConfig desktopConfig, DesktopState desktopState, DisplayController displayController) {
        this.context = context;
        this.persistentRepository = desktopPersistentRepository;
        this.mainCoroutineScope = coroutineScope;
        this.desktopConfig = desktopConfig;
        this.desktopState = desktopState;
        this.displayController = displayController;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this._isInitialized = MutableStateFlow;
        this.isInitialized = MutableStateFlow;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00e1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x00ce -> B:21:0x00d5). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getDesksToRestore(com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryState r18, int r19, kotlin.coroutines.Continuation r20) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.data.DesktopRepositoryInitializerImpl.getDesksToRestore(com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryState, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getPreservedDesksToRestore(DesktopRepositoryState desktopRepositoryState, Continuation continuation) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<T> it = desktopRepositoryState.getPreservedDisplayByUniqueIdMap().values().iterator();
        while (it.hasNext()) {
            linkedHashSet.addAll(((PreservedDisplay) it.next()).getPreservedDesktop().values());
        }
        return linkedHashSet;
    }

    private final int getTaskLimit(Desktop desktop) {
        Integer numValueOf = Integer.valueOf(this.desktopConfig.getMaxTaskLimit());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : desktop.getZOrderedTasksCount();
    }

    private final DisplayRedirectResult handleNonDefaultDisplay(int i, String str, Map<String, Integer> map, boolean z, boolean z2) {
        Set<Map.Entry<String, Integer>> setEntrySet;
        Object next;
        logV("desk=%d: displayId for uniqueDisplayId=%s not found; handling", Integer.valueOf(i), str);
        String str2 = null;
        if (map != null && (setEntrySet = map.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((Number) ((Map.Entry) next).getValue()).intValue() == 0) {
                    break;
                }
            }
            Map.Entry entry = (Map.Entry) next;
            if (entry != null) {
                str2 = (String) entry.getKey();
            }
        }
        boolean z3 = !z || z2;
        if (z3) {
            logV("Desk=%d will be restored as a transient desk.", Integer.valueOf(i));
        }
        return new DisplayRedirectResult(0, str2, true, z3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logV(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.v(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    private final void logW(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.w(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [int] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [int] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object restoreDesktop(com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryState r24, com.android.wm.shell.desktopmode.data.persistence.Desktop r25, java.util.Map<java.lang.String, java.lang.Integer> r26, boolean r27, int r28, com.android.wm.shell.desktopmode.data.DesktopRepository r29, boolean r30, java.util.List<com.android.wm.shell.desktopmode.data.DesktopRepositoryInitializer.DeskRootHelper.DeskRootRemovalRequest> r31, kotlin.coroutines.Continuation r32) {
        /*
            Method dump skipped, instructions count: 931
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.data.DesktopRepositoryInitializerImpl.restoreDesktop(com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryState, com.android.wm.shell.desktopmode.data.persistence.Desktop, java.util.Map, boolean, int, com.android.wm.shell.desktopmode.data.DesktopRepository, boolean, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object restoreRememberedBoundsRatio(DesktopRepositoryState desktopRepositoryState, DesktopRepository desktopRepository, Continuation continuation) {
        RectF rectF;
        ArrayMap<String, RectF> arrayMap = new ArrayMap<>();
        Map<String, PackageState> packageStateByPackageNameMap = desktopRepositoryState.getPackageStateByPackageNameMap();
        if (packageStateByPackageNameMap != null) {
            for (Map.Entry<String, PackageState> entry : packageStateByPackageNameMap.entrySet()) {
                String key = entry.getKey();
                com.android.wm.shell.desktopmode.data.persistence.RectF rememberedBoundsRatio = entry.getValue().getRememberedBoundsRatio();
                if (rememberedBoundsRatio != null && (rectF = toRectF(rememberedBoundsRatio)) != null) {
                    arrayMap.put(key, rectF);
                }
            }
        }
        desktopRepository.restoreRememberedBoundsRatioByPackageName(arrayMap);
        return Unit.INSTANCE;
    }

    private final Rect toRect(com.android.wm.shell.desktopmode.data.persistence.Rect rect) {
        return new Rect(rect.getLeft(), rect.getTop(), rect.getRight(), rect.getBottom());
    }

    private final RectF toRectF(com.android.wm.shell.desktopmode.data.persistence.RectF rectF) {
        return new RectF(rectF.getLeft(), rectF.getTop(), rectF.getRight(), rectF.getBottom());
    }

    @Override // com.android.wm.shell.desktopmode.data.DesktopRepositoryInitializer
    public DesktopRepositoryInitializer.DeskRootHelper getDeskRootHelper() {
        return this.deskRootHelper;
    }

    @Override // com.android.wm.shell.desktopmode.data.DesktopRepositoryInitializer
    public void initialize(DesktopUserRepositories desktopUserRepositories) {
        boolean zIsDesktopModeSupportedOnDisplay = this.desktopState.isDesktopModeSupportedOnDisplay(0);
        if (DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_PERSISTENCE.isTrue()) {
            BuildersKt.launch$default(this.mainCoroutineScope, null, null, new C18621(desktopUserRepositories, zIsDesktopModeSupportedOnDisplay, null), 3);
        } else {
            this._isInitialized.setValue(Boolean.TRUE);
        }
    }

    @Override // com.android.wm.shell.desktopmode.data.DesktopRepositoryInitializer
    public StateFlow isInitialized() {
        return this.isInitialized;
    }

    @Override // com.android.wm.shell.desktopmode.data.DesktopRepositoryInitializer
    public void setDeskRootHelper(DesktopRepositoryInitializer.DeskRootHelper deskRootHelper) {
        this.deskRootHelper = deskRootHelper;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
