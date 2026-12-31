package p

func (z Z) Check() bool { return false }
func (a A) Check() bool { return true }
func (b B) Check() bool { return b.ok }
