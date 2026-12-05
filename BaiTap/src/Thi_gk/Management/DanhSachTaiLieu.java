package Thi_gk.Management;

import java.io.*;
import java.util.*;

import Thi_gk.Entities.*;

public class DanhSachTaiLieu {
    private ArrayList<TaiLieu> list;

    public DanhSachTaiLieu(){
        list = new ArrayList<>();
    }
    public void them(TaiLieu a){
        for(TaiLieu tl : list){
            if(tl.getMaTaiLieu().equals(a.getMaTaiLieu())){
                System.out.println("Tai Lieu Da Ton Tai!");
                return;
            }
        }list.add(a);
    }
    public void lietKe(){
        for(TaiLieu tl : list){
            System.out.println(tl);
        }
    }
    public void sapXep(){
        for(int i = 0; i < list.size(); i++){
            for(int j = 1; j < list.size(); j++){
                if(list.get(i).phiMuon() < list.get(j).phiMuon()){
                    TaiLieu temp = list.get(i);
                    list.set(i, list.get(j));
                    list.set(j, temp);
                }
            }
        }
    }
    public void lietKe(String tenNhaXuatBan){
        for(TaiLieu tl : list){
            if(tl.getNhaXuatBan().toLowerCase().contains(tenNhaXuatBan.toLowerCase()))
                System.out.println(tl);
        }
    }
    public void ghiFile(String tenTep){
        try{
            FileOutputStream fo = new FileOutputStream(tenTep);
            PrintWriter pw = new PrintWriter(fo);
            for(TaiLieu a : list){
                pw.println(a.toString());
            }pw.close(); fo.close();
        }catch(IOException e){
            System.out.println("Loi Ghi File!");
        }
    }
    public void docFile(String tenFile) throws IOException{
        FileInputStream fi = new FileInputStream(tenFile);
        DataInputStream di = new DataInputStream(fi);
        String s; int dong = 0;
        while((s = di.readLine()) != null){
            dong++;
            if(s.isBlank())continue;
            try{
                StringTokenizer st = new StringTokenizer(s, "//|");
                String phanLoai = st.nextToken();
                String iD = st.nextToken();
                String name = st.nextToken();
                String nameNXB = st.nextToken();
                int year = Integer.parseInt(st.nextToken());
                int dates = Integer.parseInt(st.nextToken());
                TaiLieu tl;
                if(phanLoai.equals("SACH")){
                    String nameTacGia = st.nextToken();
                    double giaBia = Double.parseDouble(st.nextToken());
                    if(giaBia <= 0)
                        throw new Exception("Gia Bia Khong Hop Le");
                    tl = new Sach(iD, name, nameNXB, year, dates, nameTacGia, giaBia);
                }else if(phanLoai.equals("TAPCHI")){
                    int soPhatHanh = Integer.parseInt(st.nextToken());
                    if(soPhatHanh <= 0)
                        throw new Exception("So Phat Hanh Khong Hop Le");
                    tl = new TapChi(iD, name, nameNXB, year, dates, soPhatHanh);
                }else throw new ClassNotFoundException("Loai Tai Lieu Khong Hop Le!");
                them(tl);
            }catch(Exception e){
                System.out.println("Loi dong " + dong + ": " + e.getMessage());
            }
        }di.close(); fi.close();
    }
}
