package androidx.compose.ui.platform;

import androidx.collection.MutableObjectList;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class AndroidComposeView$Companion$$ExternalSyntheticLambda0 implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        synchronized (AndroidComposeView.composeViews) {
            MutableObjectList mutableObjectList = AndroidComposeView.composeViews;
            Object[] objArr = mutableObjectList.content;
            int i = mutableObjectList._size;
            for (int i2 = 0; i2 < i; i2++) {
                AndroidComposeView androidComposeView = (AndroidComposeView) objArr[i2];
                AndroidComposeView$$ExternalSyntheticLambda0 androidComposeView$$ExternalSyntheticLambda0 = new AndroidComposeView$$ExternalSyntheticLambda0(2);
                androidComposeView$$ExternalSyntheticLambda0.f$0 = androidComposeView;
                VarHandle.storeStoreFence();
                androidComposeView.post(androidComposeView$$ExternalSyntheticLambda0);
            }
        }
    }
}
