package com.shidaifufen.magic2airpods5.earbuds;
import android.content.*;
import android.os.SystemClock;
import com.shidaifufen.magic2airpods5.Xp;
/** A fixed, authenticated wake-up request from the module to the always-running SystemUI. */
public final class HonorEarbudsBootstrap {
    public static final String ACTION="com.shidaifufen.magic2airpods5.action.WAKE_NATIVE_EARBUDS";
    private static boolean installed;private static long lastWake;
    public static synchronized void install(Context context){
        if(installed)return;installed=true;
        context.registerReceiver(new BroadcastReceiver(){@Override public void onReceive(Context c,Intent i){
            android.bluetooth.BluetoothDevice device=i.getParcelableExtra(android.bluetooth.BluetoothDevice.EXTRA_DEVICE);if(device==null)return;
            try{android.os.Bundle b=new android.os.Bundle();b.putString("target",device.getAddress());
                c.getContentResolver().call(android.net.Uri.parse("content://com.shidaifufen.magic2airpods5.earbuds"),"disconnected",null,b);
            }catch(Exception ignored){}
        }},new IntentFilter(android.bluetooth.BluetoothDevice.ACTION_ACL_DISCONNECTED),Context.RECEIVER_EXPORTED);
        context.registerReceiver(new BroadcastReceiver(){@Override public void onReceive(Context c,Intent i){
            try{
                if(!ACTION.equals(i.getAction())||!"com.shidaifufen.magic2airpods5".equals(getSentFromPackage())
                        ||getSentFromUid()!=c.getPackageManager().getPackageUid("com.shidaifufen.magic2airpods5",0))return;
                long now=SystemClock.elapsedRealtime();if(now-lastWake<1500)return;lastWake=now;
                c.startService(new Intent().setClassName("com.hihonor.audioaccessorymanager","com.hihonor.productfeature.capsule.CapsuleService"));
                Xp.log("OHealthBridge.Earbuds","native_service_wake_requested");
            }catch(Exception e){Xp.log("OHealthBridge.Earbuds","native_service_wake_rejected "+e.getClass().getSimpleName());}
        }},new IntentFilter(ACTION),Context.RECEIVER_EXPORTED);
    }
}
