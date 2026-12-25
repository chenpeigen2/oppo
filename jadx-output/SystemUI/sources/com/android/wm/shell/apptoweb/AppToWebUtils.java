package com.android.wm.shell.apptoweb;

import android.app.assist.AssistContent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.verify.domain.DomainVerificationManager;
import android.content.pm.verify.domain.DomainVerificationUserState;
import android.net.Uri;
import android.view.Display;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.bubbles.BubbleFlagHelper;
import com.android.wm.shell.shared.desktopmode.DesktopState;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class AppToWebUtils {
    private static final Intent GenericBrowserIntent = new Intent().setAction("android.intent.action.VIEW").addCategory("android.intent.category.BROWSABLE").setData(Uri.parse("http:"));
    private static final String TAG = "AppToWebUtils";

    public static final boolean canShowAppLinks(Display display, DesktopState desktopState) {
        if (BubbleFlagHelper.enableBubbleToFullscreen()) {
            return desktopState.isDesktopModeSupportedOnDisplay(display);
        }
        return true;
    }

    public static final Intent getAppIntent(Uri uri, PackageManager packageManager, int i) {
        Intent intentAddFlags = new Intent("android.intent.action.VIEW", uri).addFlags(268435456);
        intentAddFlags.addFlags(1024);
        ResolveInfo resolveInfoResolveActivityAsUser = packageManager.resolveActivityAsUser(intentAddFlags, 0, i);
        if (resolveInfoResolveActivityAsUser == null || resolveInfoResolveActivityAsUser.activityInfo == null || resolveInfoResolveActivityAsUser.handleAllWebDataURI) {
            return null;
        }
        intentAddFlags.setComponent(resolveInfoResolveActivityAsUser.getComponentInfo().getComponentName());
        return intentAddFlags;
    }

    public static final Intent getBrowserIntent(Uri uri, PackageManager packageManager, int i) {
        Intent intentAddFlags = Intent.makeMainSelectorActivity("android.intent.action.MAIN", "android.intent.category.APP_BROWSER").setData(uri).addFlags(268435456);
        ResolveInfo resolveInfoResolveActivityAsUser = packageManager.resolveActivityAsUser(intentAddFlags, 0, i);
        if (resolveInfoResolveActivityAsUser == null) {
            return null;
        }
        intentAddFlags.setComponent(resolveInfoResolveActivityAsUser.getComponentInfo().getComponentName());
        return intentAddFlags;
    }

    public static final DomainVerificationUserState getDomainVerificationUserState(DomainVerificationManager domainVerificationManager, String str) {
        try {
            return domainVerificationManager.getDomainVerificationUserState(str);
        } catch (PackageManager.NameNotFoundException e) {
            ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
            String message = e.getMessage();
            message.getClass();
            ProtoLog.w(shellProtoLogGroup, "AppToWebUtils: Failed to get domain verification user state: %s", new Object[]{message});
            return null;
        }
    }

    public static final Uri getSessionWebUri(AssistContent assistContent) {
        Uri sessionTransferUri = assistContent.getSessionTransferUri();
        return sessionTransferUri == null ? assistContent.getWebUri() : sessionTransferUri;
    }

    public static final boolean isBrowserApp(Context context, String str, int i) {
        Intent intent = GenericBrowserIntent;
        intent.setPackage(str);
        for (ResolveInfo resolveInfo : context.getPackageManager().queryIntentActivitiesAsUser(intent, 131072, i)) {
            if (resolveInfo.activityInfo != null && resolveInfo.handleAllWebDataURI) {
                return true;
            }
        }
        return false;
    }
}
