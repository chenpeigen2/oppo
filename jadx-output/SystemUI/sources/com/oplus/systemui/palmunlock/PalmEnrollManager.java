package com.oplus.systemui.palmunlock;

import android.content.Context;
import android.hardware.face.FaceManager;
import android.hardware.face.OplusFaceManager;
import android.util.Log;
import android.util.SparseBooleanArray;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.ui.PromptIconState$$ExternalSyntheticOutline0;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.oplus.systemui.palmunlock.data.PalmRepositoryImpl$palmStateModel$1$1$enrollListener$1;
import com.oplus.systemui.palmunlock.data.PalmStateModel;
import com.oplus.systemui.palmunlock.utils.OplusFaceManagerHelper$Call;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PalmEnrollManager {
    public static final Companion Companion = new Companion();
    public static final String TAG = "PalmEnrollManager";
    private final Context context;
    private final Lazy faceManager$delegate;
    private final CopyOnWriteArrayList<IEnrollStateListener> mListeners;
    private final Lazy oplusFaceManager$delegate;
    private final SparseBooleanArray palmEnrolledForUser;
    private final SelectedUserInteractor selectedUserInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface IEnrollStateListener {
    }

    /* renamed from: $r8$lambda$KgNPqsDaqXny5O-aGmxJ3OReT7A, reason: not valid java name */
    public static OplusFaceManager m10354$r8$lambda$KgNPqsDaqXny5OaGmxJ3OReT7A(PalmEnrollManager palmEnrollManager) {
        return new OplusFaceManager(palmEnrollManager.context);
    }

    public static FaceManager $r8$lambda$WTZxj5Df_KxkJFlFa5PFcqqGNto(PalmEnrollManager palmEnrollManager) {
        if (palmEnrollManager.context.getPackageManager().hasSystemFeature("android.hardware.biometrics.face")) {
            return (FaceManager) palmEnrollManager.context.getSystemService(FaceManager.class);
        }
        return null;
    }

    public PalmEnrollManager(Context context, SelectedUserInteractor selectedUserInteractor) {
        this.context = context;
        this.selectedUserInteractor = selectedUserInteractor;
        PalmEnrollManager$$ExternalSyntheticLambda0 palmEnrollManager$$ExternalSyntheticLambda0 = new PalmEnrollManager$$ExternalSyntheticLambda0(0);
        palmEnrollManager$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.faceManager$delegate = LazyKt__LazyJVMKt.lazy(palmEnrollManager$$ExternalSyntheticLambda0);
        PalmEnrollManager$$ExternalSyntheticLambda0 palmEnrollManager$$ExternalSyntheticLambda02 = new PalmEnrollManager$$ExternalSyntheticLambda0(1);
        palmEnrollManager$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.oplusFaceManager$delegate = LazyKt__LazyJVMKt.lazy(palmEnrollManager$$ExternalSyntheticLambda02);
        this.palmEnrolledForUser = new SparseBooleanArray();
        this.mListeners = new CopyOnWriteArrayList<>();
    }

    private final FaceManager getFaceManager() {
        return (FaceManager) this.faceManager$delegate.getValue();
    }

    private final OplusFaceManager getOplusFaceManager() {
        return (OplusFaceManager) this.oplusFaceManager$delegate.getValue();
    }

    public final void addListener(IEnrollStateListener iEnrollStateListener) {
        this.mListeners.add(iEnrollStateListener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v7, types: [T, com.oplus.systemui.palmunlock.data.PalmStateModel, java.lang.Object] */
    public final void handleFaceEnrolledChanged(int i, SparseBooleanArray sparseBooleanArray) {
        boolean z = sparseBooleanArray.get(i);
        boolean z2 = this.palmEnrolledForUser.get(i);
        OplusFaceManagerHelper$Call oplusFaceManagerHelper$Call = OplusFaceManagerHelper$Call.INSTANCE;
        boolean zIsOplusFaceEnrolled = oplusFaceManagerHelper$Call.isOplusFaceEnrolled(getFaceManager(), i);
        boolean zIsOplusPalmEnrolled = oplusFaceManagerHelper$Call.isOplusPalmEnrolled(getOplusFaceManager(), i);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            int selectedUserId = this.selectedUserInteractor.getSelectedUserId();
            boolean z3 = this.palmEnrolledForUser.get(this.selectedUserInteractor.getSelectedUserId());
            StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("handleFaceEnrollmentsStateChanged() called with: userId = ", i, ", faceEnrolledOld = ", ", faceEnrolledNew = ", z);
            KeyguardLogger$$ExternalSyntheticOutline0.m(", palmEnrolledOld = ", ", palmEnrolledNew = ", sbM, zIsOplusFaceEnrolled, z2);
            PromptIconState$$ExternalSyntheticOutline0.m(selectedUserId, ", curUser = ", ", isPalmEnrolled() = ", sbM, zIsOplusPalmEnrolled);
            SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("PalmEnrollManager-->", "SystemUi--Keyguard", sbM, z3);
        }
        if (z != zIsOplusFaceEnrolled) {
            sparseBooleanArray.put(i, zIsOplusFaceEnrolled);
        }
        if (z2 != zIsOplusPalmEnrolled) {
            this.palmEnrolledForUser.put(i, zIsOplusPalmEnrolled);
        }
        boolean z4 = this.palmEnrolledForUser.get(i);
        Iterator<T> it = this.mListeners.iterator();
        while (it.hasNext()) {
            PalmRepositoryImpl$palmStateModel$1$1$enrollListener$1 palmRepositoryImpl$palmStateModel$1$1$enrollListener$1 = (PalmRepositoryImpl$palmStateModel$1$1$enrollListener$1) ((IEnrollStateListener) it.next());
            Ref$ObjectRef ref$ObjectRef = palmRepositoryImpl$palmStateModel$1$1$enrollListener$1.$model;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "PalmRepositoryImpl-->".concat("PalmStateModel ... onEnrollStateChanged() called with: enrolled = " + z4 + " , origin model = " + ref$ObjectRef.element));
            }
            ?? Copy$default = PalmStateModel.copy$default((PalmStateModel) ref$ObjectRef.element, false, false, false, false, palmRepositoryImpl$palmStateModel$1$1$enrollListener$1.this$0.palmEnrollManager.palmEnrolledForUser.get(palmRepositoryImpl$palmStateModel$1$1$enrollListener$1.$it), 15);
            ref$ObjectRef.element = Copy$default;
            palmRepositoryImpl$palmStateModel$1$1$enrollListener$1.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(Copy$default);
        }
    }

    public final boolean isPalmEnrolled(int i) {
        return this.palmEnrolledForUser.get(i);
    }

    public final void removeListener(IEnrollStateListener iEnrollStateListener) {
        this.mListeners.remove(iEnrollStateListener);
    }
}
