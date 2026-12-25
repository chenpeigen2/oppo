package com.android.systemui.tuner;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class TunerFragment$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ TunerFragment f$0;

    @Override // java.lang.Runnable
    public final void run() {
        TunerFragment tunerFragment = this.f$0;
        String[] strArr = TunerFragment.DEBUG_ONLY;
        if (tunerFragment.getActivity() != null) {
            tunerFragment.getActivity().finish();
        }
    }
}
