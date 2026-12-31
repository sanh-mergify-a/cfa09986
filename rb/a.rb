class A < C
  layout "x"
  before_action :require_admin

  def index
    1
  end
end
