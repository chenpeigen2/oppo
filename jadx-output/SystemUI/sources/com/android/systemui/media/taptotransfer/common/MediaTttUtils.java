package com.android.systemui.media.taptotransfer.common;

import android.content.Context;
import android.content.pm.PackageManager;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.media.taptotransfer.common.MediaTttIcon;
import com.android.systemui.temporarydisplay.chipbar.ChipbarInfo;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class MediaTttUtils {
    public static final Companion Companion = new Companion();
    public static final String WAKE_REASON_RECEIVER = "MEDIA_TRANSFER_ACTIVATED_RECEIVER";
    public static final String WAKE_REASON_SENDER = "MEDIA_TRANSFER_ACTIVATED_SENDER";
    public static final String WINDOW_TITLE_RECEIVER = "Media Transfer Chip View (Receiver)";
    public static final String WINDOW_TITLE_SENDER = "Media Transfer Chip View (Sender)";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final IconInfo getIconInfoFromPackageName(Context context, String str, boolean z, Function0 function0) {
            if (str != null) {
                PackageManager packageManager = context.getPackageManager();
                try {
                    String string = packageManager.getApplicationInfo(str, PackageManager.ApplicationInfoFlags.of(0L)).loadLabel(packageManager).toString();
                    return new IconInfo(z ? new ContentDescription.Loaded(context.getString(R.string.media_transfer_receiver_content_description_with_app_name, string)) : new ContentDescription.Loaded(string), new MediaTttIcon.Loaded(packageManager.getApplicationIcon(str)), null, true);
                } catch (PackageManager.NameNotFoundException unused) {
                    function0.invoke();
                }
            }
            return new IconInfo(z ? new ContentDescription.Resource(R.string.media_transfer_receiver_content_description_unknown_app) : new ContentDescription.Resource(R.string.media_output_dialog_unknown_launch_app_name), new MediaTttIcon.Resource(R.drawable.ic_cast), Integer.valueOf(ChipbarInfo.Companion.getDEFAULT_ICON_TINT()), false);
        }
    }
}
