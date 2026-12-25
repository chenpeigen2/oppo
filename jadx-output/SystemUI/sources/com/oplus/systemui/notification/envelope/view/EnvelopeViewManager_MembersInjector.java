package com.oplus.systemui.notification.envelope.view;

import dagger.Lazy;
import dagger.MembersInjector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class EnvelopeViewManager_MembersInjector implements MembersInjector {
    public static void injectMEnvelopeHelper(EnvelopeViewManager envelopeViewManager, Lazy lazy) {
        envelopeViewManager.mEnvelopeHelper = lazy;
    }

    public static void injectMHeadsUpHelper(EnvelopeViewManager envelopeViewManager, Lazy lazy) {
        envelopeViewManager.mHeadsUpHelper = lazy;
    }
}
