import kotlin.math.abs

// Lop PhanSo gom tu so va mau so
data class PhanSo(var tu: Int, var mau: Int) {

    // Nhap phan so tu ban phim (tu != 0, mau != 0)
    fun nhap() {
        while (true) {
            print("Nhap tu so: ")
            tu = readln().toInt()
            print("Nhap mau so: ")
            mau = readln().toInt()
            if (tu != 0 && mau != 0) break
            println("Tu so va mau so khong duoc bang 0, vui long nhap lai!")
        }
    }

    // In phan so
    fun xuat() {
        println("$tu/$mau")
    }

    // Toi gian phan so
    fun toiGian() {
        val u = ucln(abs(tu), abs(mau))
        tu /= u
        mau /= u
        // Dua mau ve duong
        if (mau < 0) {
            tu = -tu
            mau = -mau
        }
    }

    // So sanh voi phan so khac (-1 <, 0 =, 1 >)
    fun soSanh(ps: PhanSo): Int {
        val a = tu.toLong() * ps.mau
        val b = ps.tu.toLong() * mau
        return when {
            a < b -> -1
            a > b -> 1
            else -> 0
        }
    }

    // Cong voi phan so khac
    fun cong(ps: PhanSo): PhanSo {
        val tuMoi = tu * ps.mau + ps.tu * mau
        val mauMoi = mau * ps.mau
        return PhanSo(tuMoi, mauMoi).apply { toiGian() }
    }

    // Gia tri thuc cua phan so
    fun giaTri(): Double = tu.toDouble() / mau.toDouble()

    // Ham uoc chung lon nhat
    private fun ucln(a: Int, b: Int): Int = if (b == 0) a else ucln(b, a % b)
}

fun main() {
    print("Nhap so luong phan so: ")
    val n = readln().toInt()
    val dsPhanSo = Array(n) { PhanSo(1, 1) }

    println("\n=== Nhap danh sach phan so ===")
    dsPhanSo.forEachIndexed { i, ps ->
        println("Phan so thu ${i + 1}:")
        ps.nhap()
    }

    println("\n1. Danh sach phan so vua nhap")
    dsPhanSo.forEach { it.xuat() }

    println("\n2. Danh sach phan so toi gian")
    dsPhanSo.forEach { it.toiGian(); it.xuat() }

    println("\n3. Tong tat ca phan so")
    val tong = dsPhanSo.reduce { acc, ps -> acc.cong(ps) }
    tong.xuat()

    println("\n4. Phan so lon nhat")
    val lonNhat = dsPhanSo.maxByOrNull { it.giaTri() }
    lonNhat?.xuat()

    println("\n5. Sap xep giam dan")
    dsPhanSo.sortedByDescending { it.giaTri() }
        .forEach { it.xuat() }
}
