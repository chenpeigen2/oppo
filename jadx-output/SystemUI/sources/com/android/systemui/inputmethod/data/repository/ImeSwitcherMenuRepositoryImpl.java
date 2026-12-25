package com.android.systemui.inputmethod.data.repository;

import android.content.Intent;
import android.os.RemoteException;
import android.util.IndentingPrintWriter;
import android.util.Log;
import android.util.SparseArray;
import android.view.inputmethod.InputMethodManager;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.internal.inputmethod.IImeSwitcherMenu;
import com.android.internal.inputmethod.IImeSwitcherMenuListener;
import com.android.internal.inputmethod.ImeSwitcherMenuItemSafeList;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.CoreStartable;
import com.android.systemui.DependencyEx;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.inputmethod.ImeSwitcherMenuUiExt;
import com.android.systemui.inputmethod.shared.model.ImeSwitcherMenuModel;
import com.android.systemui.inputmethod.shared.model.ModelChangeListener;
import com.android.systemui.util.DumpUtilsKt;
import com.android.systemui.util.settings.GlobalSettings;
import com.android.systemui.util.settings.SecureSettings;
import com.oplus.systemui.inputmethod.ImeSwitcherMenuUiExtImpl;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ImeSwitcherMenuRepositoryImpl implements ImeSwitcherMenuRepository, CoreStartable {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ImeSwitcherMenuRepo";
    private final GlobalSettings globalSettings;
    private ImeSwitcherMenuUiExt imeSwitcherMenuUi;
    private final InputMethodManager inputMethodManager;
    private final Executor mainExecutor;
    private final SecureSettings secureSettings;
    private IImeSwitcherMenuListener systemServerListener;
    private final IImeSwitcherMenuImpl impl = new IImeSwitcherMenuImpl();
    private final SparseArray<ImeSwitcherMenuModel> models = new SparseArray<>();
    private final CopyOnWriteArrayList<ModelChangeListener> modelChangeListeners = new CopyOnWriteArrayList<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class IImeSwitcherMenuImpl extends IImeSwitcherMenu.Stub {
        public IImeSwitcherMenuImpl() {
        }

        public void hide(int i) {
            Executor executor = ImeSwitcherMenuRepositoryImpl.this.mainExecutor;
            ImeSwitcherMenuRepositoryImpl imeSwitcherMenuRepositoryImpl = ImeSwitcherMenuRepositoryImpl.this;
            ImeSwitcherMenuRepositoryImpl$IImeSwitcherMenuImpl$hide$1 imeSwitcherMenuRepositoryImpl$IImeSwitcherMenuImpl$hide$1 = new ImeSwitcherMenuRepositoryImpl$IImeSwitcherMenuImpl$hide$1();
            imeSwitcherMenuRepositoryImpl$IImeSwitcherMenuImpl$hide$1.this$0 = imeSwitcherMenuRepositoryImpl;
            imeSwitcherMenuRepositoryImpl$IImeSwitcherMenuImpl$hide$1.$userId = i;
            VarHandle.storeStoreFence();
            executor.execute(imeSwitcherMenuRepositoryImpl$IImeSwitcherMenuImpl$hide$1);
        }

        public void notifyImeAndSubtypeChanged(String str, int i, Intent intent, int i2) {
            Executor executor = ImeSwitcherMenuRepositoryImpl.this.mainExecutor;
            ImeSwitcherMenuRepositoryImpl imeSwitcherMenuRepositoryImpl = ImeSwitcherMenuRepositoryImpl.this;
            ImeSwitcherMenuRepositoryImpl$IImeSwitcherMenuImpl$notifyImeAndSubtypeChanged$1 imeSwitcherMenuRepositoryImpl$IImeSwitcherMenuImpl$notifyImeAndSubtypeChanged$1 = new ImeSwitcherMenuRepositoryImpl$IImeSwitcherMenuImpl$notifyImeAndSubtypeChanged$1();
            imeSwitcherMenuRepositoryImpl$IImeSwitcherMenuImpl$notifyImeAndSubtypeChanged$1.this$0 = imeSwitcherMenuRepositoryImpl;
            imeSwitcherMenuRepositoryImpl$IImeSwitcherMenuImpl$notifyImeAndSubtypeChanged$1.$userId = i2;
            imeSwitcherMenuRepositoryImpl$IImeSwitcherMenuImpl$notifyImeAndSubtypeChanged$1.$selectedImeId = str;
            imeSwitcherMenuRepositoryImpl$IImeSwitcherMenuImpl$notifyImeAndSubtypeChanged$1.$selectedSubtypeIndex = i;
            imeSwitcherMenuRepositoryImpl$IImeSwitcherMenuImpl$notifyImeAndSubtypeChanged$1.$selectedImeSettingsIntent = intent;
            VarHandle.storeStoreFence();
            executor.execute(imeSwitcherMenuRepositoryImpl$IImeSwitcherMenuImpl$notifyImeAndSubtypeChanged$1);
        }

        public void registerListener(IImeSwitcherMenuListener iImeSwitcherMenuListener) {
            Executor executor = ImeSwitcherMenuRepositoryImpl.this.mainExecutor;
            ImeSwitcherMenuRepositoryImpl imeSwitcherMenuRepositoryImpl = ImeSwitcherMenuRepositoryImpl.this;
            ImeSwitcherMenuRepositoryImpl$IImeSwitcherMenuImpl$registerListener$1 imeSwitcherMenuRepositoryImpl$IImeSwitcherMenuImpl$registerListener$1 = new ImeSwitcherMenuRepositoryImpl$IImeSwitcherMenuImpl$registerListener$1();
            imeSwitcherMenuRepositoryImpl$IImeSwitcherMenuImpl$registerListener$1.this$0 = imeSwitcherMenuRepositoryImpl;
            imeSwitcherMenuRepositoryImpl$IImeSwitcherMenuImpl$registerListener$1.$listener = iImeSwitcherMenuListener;
            VarHandle.storeStoreFence();
            executor.execute(imeSwitcherMenuRepositoryImpl$IImeSwitcherMenuImpl$registerListener$1);
        }

        public void show(ImeSwitcherMenuItemSafeList imeSwitcherMenuItemSafeList, String str, int i, Intent intent, boolean z, int i2, int i3, int i4) {
            Executor executor = ImeSwitcherMenuRepositoryImpl.this.mainExecutor;
            ImeSwitcherMenuRepositoryImpl imeSwitcherMenuRepositoryImpl = ImeSwitcherMenuRepositoryImpl.this;
            ImeSwitcherMenuRepositoryImpl$IImeSwitcherMenuImpl$show$1 imeSwitcherMenuRepositoryImpl$IImeSwitcherMenuImpl$show$1 = new ImeSwitcherMenuRepositoryImpl$IImeSwitcherMenuImpl$show$1();
            imeSwitcherMenuRepositoryImpl$IImeSwitcherMenuImpl$show$1.$items = imeSwitcherMenuItemSafeList;
            imeSwitcherMenuRepositoryImpl$IImeSwitcherMenuImpl$show$1.$selectedImeId = str;
            imeSwitcherMenuRepositoryImpl$IImeSwitcherMenuImpl$show$1.$selectedSubtypeIndex = i;
            imeSwitcherMenuRepositoryImpl$IImeSwitcherMenuImpl$show$1.$selectedImeSettingsIntent = intent;
            imeSwitcherMenuRepositoryImpl$IImeSwitcherMenuImpl$show$1.$isScreenLocked = z;
            imeSwitcherMenuRepositoryImpl$IImeSwitcherMenuImpl$show$1.$entryPoint = i2;
            imeSwitcherMenuRepositoryImpl$IImeSwitcherMenuImpl$show$1.$displayId = i3;
            imeSwitcherMenuRepositoryImpl$IImeSwitcherMenuImpl$show$1.this$0 = imeSwitcherMenuRepositoryImpl;
            imeSwitcherMenuRepositoryImpl$IImeSwitcherMenuImpl$show$1.$userId = i4;
            VarHandle.storeStoreFence();
            executor.execute(imeSwitcherMenuRepositoryImpl$IImeSwitcherMenuImpl$show$1);
        }
    }

    public ImeSwitcherMenuRepositoryImpl(SecureSettings secureSettings, GlobalSettings globalSettings, InputMethodManager inputMethodManager, Executor executor) {
        this.secureSettings = secureSettings;
        this.globalSettings = globalSettings;
        this.inputMethodManager = inputMethodManager;
        this.mainExecutor = executor;
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        indentingPrintWriterAsIndenting.append(TAG).println(UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
        indentingPrintWriterAsIndenting.increaseIndent();
        try {
            indentingPrintWriterAsIndenting.println("models: " + this.models);
        } finally {
            indentingPrintWriterAsIndenting.decreaseIndent();
        }
    }

    @Override // com.android.systemui.inputmethod.data.repository.ImeSwitcherMenuRepository
    public ImeSwitcherMenuModel getModel(int i) {
        return this.models.get(i);
    }

    @Override // com.android.systemui.inputmethod.data.repository.ImeSwitcherMenuRepository
    public void notifyImeAndSubtypeSelected(String str, int i, int i2) {
        try {
            IImeSwitcherMenuListener iImeSwitcherMenuListener = this.systemServerListener;
            if (iImeSwitcherMenuListener != null) {
                iImeSwitcherMenuListener.onImeAndSubtypeSelected(str, i, i2);
            }
        } catch (RemoteException e) {
            StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(i, "Failed to notify listener of new selected IME: ", str, " and subtype index: ", " for user: ");
            sbM4621m.append(i2);
            Log.e(TAG, sbM4621m.toString(), e);
        }
    }

    public final void notifyVisibilityChanged(int i, int i2, boolean z) {
        if (!z) {
            updateModel(i2, null);
        }
        try {
            IImeSwitcherMenuListener iImeSwitcherMenuListener = this.systemServerListener;
            if (iImeSwitcherMenuListener != null) {
                iImeSwitcherMenuListener.onVisibilityChanged(z, i, i2);
            }
        } catch (RemoteException e) {
            StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m("Failed to notify listener of new visibility: ", i2, " for user: ", " and display: ", z);
            sbM.append(i);
            Log.e(TAG, sbM.toString(), e);
        }
    }

    @Override // com.android.systemui.inputmethod.data.repository.ImeSwitcherMenuRepository
    public void registerModelChangeListener(ModelChangeListener modelChangeListener) {
        this.modelChangeListeners.add(modelChangeListener);
    }

    public final boolean shouldShowSettingsButton(int i) {
        return (this.globalSettings.getInt("device_provisioned", 0) != 0) && (this.secureSettings.getIntForUser("user_setup_complete", 0, i) != 0);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        this.imeSwitcherMenuUi = (ImeSwitcherMenuUiExt) DependencyEx.sDependency.getDependency(ImeSwitcherMenuUiExt.class);
        this.inputMethodManager.registerImeSwitcherMenu(this.impl);
    }

    @Override // com.android.systemui.inputmethod.data.repository.ImeSwitcherMenuRepository
    public void unregisterModelChangeListener(ModelChangeListener modelChangeListener) {
        this.modelChangeListeners.remove(modelChangeListener);
    }

    public final void updateModel(int i, ImeSwitcherMenuModel imeSwitcherMenuModel) {
        if (Intrinsics.areEqual(this.models.get(i), imeSwitcherMenuModel)) {
            return;
        }
        SparseArray<ImeSwitcherMenuModel> sparseArray = this.models;
        if (imeSwitcherMenuModel != null) {
            sparseArray.put(i, imeSwitcherMenuModel);
        } else {
            sparseArray.remove(i);
        }
        ImeSwitcherMenuUiExt imeSwitcherMenuUiExt = this.imeSwitcherMenuUi;
        if (imeSwitcherMenuUiExt == null || !((ImeSwitcherMenuUiExtImpl) imeSwitcherMenuUiExt).isCOUIStyle) {
            Iterator<T> it = this.modelChangeListeners.iterator();
            while (it.hasNext()) {
                ((ModelChangeListener) it.next()).onChanged(i, imeSwitcherMenuModel);
            }
        } else if (imeSwitcherMenuModel == null) {
            imeSwitcherMenuUiExt.dismiss(i);
        } else {
            imeSwitcherMenuUiExt.show(i, imeSwitcherMenuModel);
        }
    }
}
