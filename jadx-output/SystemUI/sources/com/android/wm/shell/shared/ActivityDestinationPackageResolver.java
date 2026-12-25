package com.android.wm.shell.shared;

import android.app.IActivityTaskManager;
import android.os.RemoteException;
import android.util.Log;
import com.android.systemui.recordissue.IssueRecordingState;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ActivityDestinationPackageResolver {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "PackageResolver";

    public static final String getDestinationPackage(IActivityTaskManager iActivityTaskManager, String str) {
        return Companion.getDestinationPackage(iActivityTaskManager, str);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getDestinationPackage(IActivityTaskManager iActivityTaskManager, String str) {
            try {
                String destinationPackage = iActivityTaskManager.getDestinationPackage(str);
                destinationPackage.getClass();
                return destinationPackage;
            } catch (RemoteException e) {
                Log.w(ActivityDestinationPackageResolver.TAG, "Unable to get destination package for " + str + IssueRecordingState.TAG_TITLE_DELIMITER + e.getMessage());
                return str;
            }
        }

        private Companion() {
        }
    }
}
