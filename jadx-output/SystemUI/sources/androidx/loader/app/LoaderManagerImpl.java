package androidx.loader.app;

import androidx.collection.SparseArrayCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.android.systemui.recordissue.IssueRecordingState;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.io.PrintWriter;
import kotlin.reflect.KClass;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LoaderManagerImpl extends LoaderManager {
    public LifecycleOwner mLifecycleOwner;
    public LoaderViewModel mLoaderViewModel;

    public final void dump(String str, PrintWriter printWriter) {
        SparseArrayCompat sparseArrayCompat = this.mLoaderViewModel.mLoaders;
        if (sparseArrayCompat.size() > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            if (sparseArrayCompat.size() <= 0) {
                return;
            }
            if (sparseArrayCompat.valueAt(0) != null) {
                Status$$ExternalSyntheticBUOutline0.m();
                return;
            }
            printWriter.print(str);
            printWriter.print("  #");
            printWriter.print(sparseArrayCompat.keyAt(0));
            printWriter.print(IssueRecordingState.TAG_TITLE_DELIMITER);
            throw null;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        LifecycleOwner lifecycleOwner = this.mLifecycleOwner;
        sb.append(lifecycleOwner.getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(lifecycleOwner)));
        sb.append("}}");
        return sb.toString();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class LoaderViewModel extends ViewModel {
        public static final AnonymousClass1 FACTORY = new AnonymousClass1();
        public final SparseArrayCompat mLoaders = new SparseArrayCompat(0);

        @Override // androidx.lifecycle.ViewModel
        public final void onCleared() {
            SparseArrayCompat sparseArrayCompat = this.mLoaders;
            if (sparseArrayCompat.size() > 0) {
                sparseArrayCompat.valueAt(0).getClass();
                Status$$ExternalSyntheticBUOutline0.m();
                return;
            }
            int i = sparseArrayCompat.size;
            Object[] objArr = sparseArrayCompat.values;
            for (int i2 = 0; i2 < i; i2++) {
                objArr[i2] = null;
            }
            sparseArrayCompat.size = 0;
            sparseArrayCompat.garbage = false;
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: androidx.loader.app.LoaderManagerImpl$LoaderViewModel$1, reason: invalid class name */
        public final class AnonymousClass1 implements ViewModelProvider.Factory {
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final ViewModel create(Class cls) {
                return new LoaderViewModel();
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public /* bridge */ /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                return super.create(kClass, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public /* bridge */ /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return super.create(cls, creationExtras);
            }
        }
    }
}
