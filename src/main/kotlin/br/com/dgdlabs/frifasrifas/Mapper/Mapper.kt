package br.com.dgdlabs.frifasrifas.Mapper

interface Mapper<T, U> {
    fun map(t: T): U
}