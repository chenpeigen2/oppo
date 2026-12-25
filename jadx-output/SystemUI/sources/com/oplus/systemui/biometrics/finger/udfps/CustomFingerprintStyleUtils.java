package com.oplus.systemui.biometrics.finger.udfps;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.keyguard.anim.transition.OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class CustomFingerprintStyleUtils {
    public static final Companion Companion = new Companion();
    private static final String FILE_PATH_IMAGE = "content://com.oplus.settings.feature.fingerprint.FingerprintAnimStyleRm.fileprovider/settings_file/";
    private static final String ICON_ROOT_DIRECTORY = "/data/oplus/os/";
    private static final String ICON_SAVE_NAME = "custom_icon.png";
    private static final String TAG = "CustomFingerprintStyleUtils";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        private final String getIconFilePath() {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor.getCurrentUser(), CustomFingerprintStyleUtils.ICON_ROOT_DIRECTORY, CustomFingerprintStyleUtils.ICON_SAVE_NAME);
        }

        public final Bitmap getBitmapFromFPDirectory() {
            try {
                File file = new File(CustomFingerprintStyleUtils.ICON_ROOT_DIRECTORY);
                if (file.exists() && file.isDirectory()) {
                    File file2 = new File(getIconFilePath());
                    if (file2.exists() && file2.canRead()) {
                        return BitmapFactory.decodeFile(file2.getAbsolutePath());
                    }
                    KgdLogUtil.e(CustomFingerprintStyleUtils.TAG, "File does not exist or cannot be read");
                    return null;
                }
                KgdLogUtil.e(CustomFingerprintStyleUtils.TAG, "Directory does not exist or is not a directory");
                return null;
            } catch (SecurityException e) {
                OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("Security exception when accessing fingerprint icon: ", e.getMessage(), CustomFingerprintStyleUtils.TAG);
                return null;
            }
        }

        public final void saveCustomFingerprintIcon(Context context, String str) {
            Object objM10817constructorimpl;
            if (str == null || str.length() == 0) {
                KgdLogUtil.e(CustomFingerprintStyleUtils.TAG, "saveCustomFingerprintIcon: fileName is null or empty");
                return;
            }
            File file = new File(CustomFingerprintStyleUtils.ICON_ROOT_DIRECTORY);
            if (!file.exists() && !file.mkdirs()) {
                KgdLogUtil.e(CustomFingerprintStyleUtils.TAG, "Failed to create directory");
                return;
            }
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(Uri.parse(CustomFingerprintStyleUtils.FILE_PATH_IMAGE + str), "r");
                Unit unit = null;
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    try {
                        FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                        try {
                            FileOutputStream fileOutputStream = new FileOutputStream(getIconFilePath());
                            try {
                                try {
                                    KgdLogUtil.i(CustomFingerprintStyleUtils.TAG, "bytesCopied ： " + ((int) ByteStreamsKt.copyTo(fileInputStream, fileOutputStream, 256)));
                                    CloseableKt.closeFinally(fileOutputStream, null);
                                    CloseableKt.closeFinally(fileInputStream, null);
                                    CloseableKt.closeFinally(parcelFileDescriptorOpenFileDescriptor, null);
                                    unit = Unit.INSTANCE;
                                } finally {
                                    fileOutputStream.flush();
                                }
                            } finally {
                            }
                        } finally {
                        }
                    } finally {
                    }
                }
                objM10817constructorimpl = Result.m10817constructorimpl(unit);
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl != null) {
                OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("saveCustomFingerprintIcon, Save fail", thM10818exceptionOrNullimpl.getMessage(), CustomFingerprintStyleUtils.TAG);
            }
            File file2 = new File(getIconFilePath());
            if (file2.exists()) {
                file2.setReadable(true, false);
            }
        }
    }
}
