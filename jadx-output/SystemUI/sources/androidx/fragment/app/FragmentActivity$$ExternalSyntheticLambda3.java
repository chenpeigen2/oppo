package androidx.fragment.app;

import android.content.Context;
import androidx.activity.contextaware.OnContextAvailableListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class FragmentActivity$$ExternalSyntheticLambda3 implements OnContextAvailableListener {
    public /* synthetic */ FragmentActivity f$0;

    @Override // androidx.activity.contextaware.OnContextAvailableListener
    public final void onContextAvailable(Context context) {
        FragmentHostCallback fragmentHostCallback = this.f$0.mFragments.mHost;
        fragmentHostCallback.getFragmentManager().attachController(fragmentHostCallback, fragmentHostCallback, null);
    }
}
