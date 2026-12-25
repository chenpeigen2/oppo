package com.oplus.compatmode;

import com.oplus.compactwindow.IOplusCompactWindowObserver;
import com.oplus.compactwindow.OplusCompactWindowInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class OplusCompatModeManager {
    private OplusCompatModeManager() {
    }

    public static OplusCompatModeManager getInstance() {
        return new OplusCompatModeManager();
    }

    public void compatUIInit() {
    }

    public OplusCompactWindowInfo getCompactWindowInfo(int i) {
        return null;
    }

    public int moveCompatModeWindowToLeft(int i) {
        return -1;
    }

    public int moveCompatModeWindowToRight(int i) {
        return -1;
    }

    public boolean registerCompactWindowObserver(IOplusCompactWindowObserver iOplusCompactWindowObserver) {
        return false;
    }

    public void restartProcessAsUser(String str, int i) {
    }

    public boolean unregisterCompactWindowObserver(IOplusCompactWindowObserver iOplusCompactWindowObserver) {
        return false;
    }
}
